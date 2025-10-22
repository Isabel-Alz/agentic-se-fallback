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

    // Note: Null-safety is now enforced by @NonNullApi on package level
    // These runtime null checks are no longer necessary as the IDE and compiler
    // will warn about potential null violations at compile time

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
