package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookRoomUseCaseTest {

    @Mock
    private RoomRepository roomRepository;

    private BookRoomUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new BookRoomUseCase(roomRepository);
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

        Room room = Room.create(roomId, "Meeting Room 1");
        when(roomRepository.findById(roomId)).thenReturn(Optional.of(room));
        when(roomRepository.save(any(Room.class))).thenReturn(room);

        // When
        UUID bookingId = useCase.bookRoom(roomId, employeeId, period);

        // Then
        assertNotNull(bookingId);
        verify(roomRepository).findById(roomId);
        verify(roomRepository).save(room);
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

        when(roomRepository.findById(roomId)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(
            RoomNotFoundException.class,
            () -> useCase.bookRoom(roomId, employeeId, period)
        );

        verify(roomRepository).findById(roomId);
        verify(roomRepository, never()).save(any());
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

        Room room = Room.create(roomId, "Meeting Room 1");
        // Add existing booking
        room.bookRoom(
            new EmployeeId("emp-max"),
            period
        );

        when(roomRepository.findById(roomId)).thenReturn(Optional.of(room));

        // When & Then
        assertThrows(
            RoomNotAvailableException.class,
            () -> useCase.bookRoom(roomId, employeeId, period)
        );

        verify(roomRepository).findById(roomId);
        verify(roomRepository, never()).save(any());
    }

    @Test
    void shouldSaveRoomAfterSuccessfulBooking() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        Room room = Room.create(roomId, "Meeting Room 1");
        when(roomRepository.findById(roomId)).thenReturn(Optional.of(room));
        when(roomRepository.save(any(Room.class))).thenReturn(room);

        // When
        useCase.bookRoom(roomId, employeeId, period);

        // Then
        verify(roomRepository).save(argThat(savedRoom ->
            savedRoom.getBookings().size() == 1 &&
            savedRoom.getBookings().get(0).employeeId().equals(employeeId) &&
            savedRoom.getBookings().get(0).period().equals(period)
        ));
    }
}
