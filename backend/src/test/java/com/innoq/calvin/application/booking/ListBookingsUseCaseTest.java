package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListBookingsUseCaseTest {

    @Mock
    private BookingRepository bookingRepository;

    private ListBookingsUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new ListBookingsUseCase(bookingRepository);
    }

    @Test
    void shouldReturnEmptyListWhenNoBookings() {
        // Given
        when(bookingRepository.findAll()).thenReturn(new HashSet<>());

        // When
        List<Booking> result = useCase.listAllBookings();

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(bookingRepository).findAll();
    }

    @Test
    void shouldReturnAllBookings() {
        // Given
        Set<Booking> bookings = new HashSet<>();
        bookings.add(Booking.create(
            new RoomId("meeting-room-1"),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            ),
            "Team Meeting"
        ));
        bookings.add(Booking.create(
            new RoomId("meeting-room-2"),
            new EmployeeId("emp-max"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 18, 14, 0),
                LocalDateTime.of(2025, 10, 18, 16, 0)
            ),
            "Project Review"
        ));

        when(bookingRepository.findAll()).thenReturn(bookings);

        // When
        List<Booking> result = useCase.listAllBookings();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(bookingRepository).findAll();
    }

    @Test
    void shouldSortBookingsByStartTimeAscending() {
        // Given
        Set<Booking> bookings = new HashSet<>();

        Booking booking1 = Booking.create(
            new RoomId("meeting-room-1"),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 14, 0),
                LocalDateTime.of(2025, 10, 17, 16, 0)
            ),
            "Afternoon Session"
        );

        Booking booking2 = Booking.create(
            new RoomId("meeting-room-2"),
            new EmployeeId("emp-max"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            ),
            "Late Morning Meeting"
        );

        Booking booking3 = Booking.create(
            new RoomId("meeting-room-3"),
            new EmployeeId("emp-anna"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 8, 0),
                LocalDateTime.of(2025, 10, 17, 10, 0)
            ),
            "Early Meeting"
        );

        bookings.add(booking1);
        bookings.add(booking2);
        bookings.add(booking3);

        when(bookingRepository.findAll()).thenReturn(bookings);

        // When
        List<Booking> result = useCase.listAllBookings();

        // Then
        assertEquals(3, result.size());
        // Should be sorted: booking3 (08:00), booking2 (10:00), booking1 (14:00)
        assertEquals(LocalDateTime.of(2025, 10, 17, 8, 0), result.get(0).period().startTime());
        assertEquals(LocalDateTime.of(2025, 10, 17, 10, 0), result.get(1).period().startTime());
        assertEquals(LocalDateTime.of(2025, 10, 17, 14, 0), result.get(2).period().startTime());
    }

    @Test
    void shouldSortBookingsAcrossMultipleDays() {
        // Given
        Set<Booking> bookings = new HashSet<>();

        Booking tomorrow = Booking.create(
            new RoomId("meeting-room-1"),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 18, 10, 0),
                LocalDateTime.of(2025, 10, 18, 12, 0)
            ),
            "Tomorrow Meeting"
        );

        Booking today = Booking.create(
            new RoomId("meeting-room-2"),
            new EmployeeId("emp-max"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 14, 0),
                LocalDateTime.of(2025, 10, 17, 16, 0)
            ),
            "Today Meeting"
        );

        bookings.add(tomorrow);
        bookings.add(today);

        when(bookingRepository.findAll()).thenReturn(bookings);

        // When
        List<Booking> result = useCase.listAllBookings();

        // Then
        assertEquals(2, result.size());
        // Should be sorted: today before tomorrow
        assertEquals(LocalDateTime.of(2025, 10, 17, 14, 0), result.get(0).period().startTime());
        assertEquals(LocalDateTime.of(2025, 10, 18, 10, 0), result.get(1).period().startTime());
    }
}
