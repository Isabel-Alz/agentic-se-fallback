package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookRoomUseCaseTest {

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private BookingRepository bookingRepository;

    private BookRoomUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new BookRoomUseCase(roomRepository, bookingRepository);
    }

    @Test
    void shouldBookRoomSuccessfully() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );
        String meetingTitle = "Sprint Planning";

        Room room = Room.create(roomId);
        Set<Booking> existingBookings = new HashSet<>();

        when(roomRepository.findById(roomId)).thenReturn(Optional.of(room));
        when(bookingRepository.findByRoomId(roomId)).thenReturn(existingBookings);
        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        BookingId bookingId = useCase.bookRoom(roomId, employeeId, period, meetingTitle);

        // Then
        assertNotNull(bookingId);
        verify(roomRepository).findById(roomId);
        verify(bookingRepository).findByRoomId(roomId);
        verify(bookingRepository).save(any(Booking.class));
    }

    @Test
    void shouldThrowExceptionWhenRoomNotFound() {
        // Given
        RoomId roomId = new RoomId("non-existent-room");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );
        String meetingTitle = "Team Meeting";

        when(roomRepository.findById(roomId)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(
            RoomNotFoundException.class,
            () -> useCase.bookRoom(roomId, employeeId, period, meetingTitle)
        );

        verify(roomRepository).findById(roomId);
        verify(bookingRepository, never()).findByRoomId(any());
        verify(bookingRepository, never()).save(any());
    }

    @Test
    void shouldPropagateRoomNotAvailableException() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );
        String meetingTitle = "Daily Standup";

        Room room = Room.create(roomId);
        Set<Booking> existingBookings = new HashSet<>();

        // Add overlapping booking
        Booking existingBooking = Booking.create(
            roomId,
            new EmployeeId("emp-max"),
            period,
            "Existing Meeting"
        );
        existingBookings.add(existingBooking);

        when(roomRepository.findById(roomId)).thenReturn(Optional.of(room));
        when(bookingRepository.findByRoomId(roomId)).thenReturn(existingBookings);

        // When & Then
        assertThrows(
            RoomNotAvailableException.class,
            () -> useCase.bookRoom(roomId, employeeId, period, meetingTitle)
        );

        verify(roomRepository).findById(roomId);
        verify(bookingRepository).findByRoomId(roomId);
        verify(bookingRepository, never()).save(any());
    }

    @Test
    void shouldSaveBookingAfterSuccessfulBooking() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );
        String meetingTitle = "Code Review";

        Room room = Room.create(roomId);
        Set<Booking> existingBookings = new HashSet<>();

        when(roomRepository.findById(roomId)).thenReturn(Optional.of(room));
        when(bookingRepository.findByRoomId(roomId)).thenReturn(existingBookings);
        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        useCase.bookRoom(roomId, employeeId, period, meetingTitle);

        // Then
        verify(bookingRepository).save(argThat(booking ->
            booking.roomId().equals(roomId) &&
            booking.employeeId().equals(employeeId) &&
            booking.period().equals(period) &&
            booking.meetingTitle().equals("Code Review")
        ));
    }
}
