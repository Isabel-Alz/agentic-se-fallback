package com.innoq.calvin.domain.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    @Test
    void shouldCreateValidBooking() {
        // Given
        UUID id = UUID.randomUUID();
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        Booking booking = new Booking(id, employeeId, period);

        // Then
        assertEquals(id, booking.id());
        assertEquals(employeeId, booking.employeeId());
        assertEquals(period, booking.period());
    }

    @Test
    void shouldRejectNullId() {
        // Given
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(NullPointerException.class, () -> new Booking(null, employeeId, period));
    }

    @Test
    void shouldRejectNullEmployeeId() {
        // Given
        UUID id = UUID.randomUUID();
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(NullPointerException.class, () -> new Booking(id, null, period));
    }

    @Test
    void shouldRejectNullPeriod() {
        // Given
        UUID id = UUID.randomUUID();
        EmployeeId employeeId = new EmployeeId("emp-torben");

        // When & Then
        assertThrows(NullPointerException.class, () -> new Booking(id, employeeId, null));
    }

    @Test
    void shouldProvideAccessToEmployeeId() {
        // Given
        Booking booking = new Booking(
            UUID.randomUUID(),
            new EmployeeId("emp-max"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );

        // When
        EmployeeId result = booking.employeeId();

        // Then
        assertEquals("emp-max", result.value());
    }

    @Test
    void shouldProvideAccessToPeriod() {
        // Given
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );
        Booking booking = new Booking(
            UUID.randomUUID(),
            new EmployeeId("emp-anna"),
            period
        );

        // When
        BookingPeriod result = booking.period();

        // Then
        assertEquals(period, result);
    }
}
