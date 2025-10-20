package com.innoq.calvin.domain.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    @Test
    void shouldCreateValidBooking() {
        // Given
        BookingId id = BookingId.generate();
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        Booking booking = new Booking(id, roomId, employeeId, period, 0);

        // Then
        assertEquals(id, booking.id());
        assertEquals(roomId, booking.roomId());
        assertEquals(employeeId, booking.employeeId());
        assertEquals(period, booking.period());
        assertEquals(0, booking.version());
    }

    @Test
    void shouldCreateBookingViaFactoryMethod() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        Booking booking = Booking.create(roomId, employeeId, period);

        // Then
        assertNotNull(booking.id());
        assertEquals(roomId, booking.roomId());
        assertEquals(employeeId, booking.employeeId());
        assertEquals(period, booking.period());
        assertEquals(0, booking.version());
    }

    @Test
    void shouldRejectNullId() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(NullPointerException.class, () -> new Booking(null, roomId, employeeId, period, 0));
    }

    @Test
    void shouldRejectNullRoomId() {
        // Given
        BookingId id = BookingId.generate();
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(NullPointerException.class, () -> new Booking(id, null, employeeId, period, 0));
    }

    @Test
    void shouldRejectNullEmployeeId() {
        // Given
        BookingId id = BookingId.generate();
        RoomId roomId = new RoomId("meeting-room-1");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(NullPointerException.class, () -> new Booking(id, roomId, null, period, 0));
    }

    @Test
    void shouldRejectNullPeriod() {
        // Given
        BookingId id = BookingId.generate();
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");

        // When & Then
        assertThrows(NullPointerException.class, () -> new Booking(id, roomId, employeeId, null, 0));
    }

    @Test
    void shouldProvideAccessToEmployeeId() {
        // Given
        Booking booking = Booking.create(
            new RoomId("meeting-room-1"),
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
        Booking booking = Booking.create(
            new RoomId("meeting-room-1"),
            new EmployeeId("emp-anna"),
            period
        );

        // When
        BookingPeriod result = booking.period();

        // Then
        assertEquals(period, result);
    }
}
