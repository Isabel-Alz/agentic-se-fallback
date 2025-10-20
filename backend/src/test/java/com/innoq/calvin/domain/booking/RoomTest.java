package com.innoq.calvin.domain.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    void shouldCreateRoom() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");

        // When
        Room room = Room.create(roomId);

        // Then
        assertNotNull(room);
        assertEquals(roomId, room.getId());
        assertTrue(room.getBookings().isEmpty());
    }

    @Test
    void shouldBookRoomWhenAvailable() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        UUID bookingId = room.bookRoom(employeeId, period);

        // Then
        assertNotNull(bookingId);
        assertEquals(1, room.getBookings().size());

        Booking booking = room.getBookings().iterator().next();
        assertEquals(bookingId, booking.id());
        assertEquals(employeeId, booking.employeeId());
        assertEquals(period, booking.period());
    }

    @Test
    void shouldThrowExceptionWhenRoomNotAvailable() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));

        // First booking
        room.bookRoom(
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );

        // Overlapping booking attempt
        EmployeeId employeeId = new EmployeeId("emp-max");
        BookingPeriod overlappingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 11, 0),
            LocalDateTime.of(2025, 10, 17, 13, 0)
        );

        // When & Then
        assertThrows(
            RoomNotAvailableException.class,
            () -> room.bookRoom(employeeId, overlappingPeriod)
        );
    }

    @Test
    void shouldAllowBookingWhenPeriodsDoNotOverlap() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));

        // First booking
        room.bookRoom(
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );

        // Non-overlapping booking
        EmployeeId employeeId = new EmployeeId("emp-max");
        BookingPeriod nonOverlappingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 12, 0),
            LocalDateTime.of(2025, 10, 17, 14, 0)
        );

        // When
        UUID bookingId = room.bookRoom(employeeId, nonOverlappingPeriod);

        // Then
        assertNotNull(bookingId);
        assertEquals(2, room.getBookings().size());
    }

    @Test
    void shouldDetectOverlapWhenNewBookingContainsExisting() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));

        // First booking
        room.bookRoom(
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );

        // Larger overlapping booking attempt
        EmployeeId employeeId = new EmployeeId("emp-max");
        BookingPeriod containingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 9, 0),
            LocalDateTime.of(2025, 10, 17, 14, 0)
        );

        // When & Then
        assertThrows(
            RoomNotAvailableException.class,
            () -> room.bookRoom(employeeId, containingPeriod)
        );
    }

    @Test
    void shouldDetectOverlapWhenNewBookingIsContainedInExisting() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));

        // First larger booking
        room.bookRoom(
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 9, 0),
                LocalDateTime.of(2025, 10, 17, 14, 0)
            )
        );

        // Smaller contained booking attempt
        EmployeeId employeeId = new EmployeeId("emp-max");
        BookingPeriod containedPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(
            RoomNotAvailableException.class,
            () -> room.bookRoom(employeeId, containedPeriod)
        );
    }

    @Test
    void shouldAllowMultipleNonOverlappingBookings() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));

        // When
        room.bookRoom(
            new EmployeeId("emp-anna"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 8, 0),
                LocalDateTime.of(2025, 10, 17, 10, 0)
            )
        );
        room.bookRoom(
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );
        room.bookRoom(
            new EmployeeId("emp-max"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 14, 0),
                LocalDateTime.of(2025, 10, 17, 16, 0)
            )
        );

        // Then
        assertEquals(3, room.getBookings().size());
    }

    @Test
    void shouldRejectNullEmployeeId() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(NullPointerException.class, () -> room.bookRoom(null, period));
    }

    @Test
    void shouldRejectNullPeriod() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        EmployeeId employeeId = new EmployeeId("emp-torben");

        // When & Then
        assertThrows(NullPointerException.class, () -> room.bookRoom(employeeId, null));
    }

    @Test
    void shouldReturnTrueWhenRoomIsAvailable() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        BookingPeriod requestedPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        boolean isAvailable = room.isAvailable(requestedPeriod);

        // Then
        assertTrue(isAvailable);
    }

    @Test
    void shouldReturnFalseWhenRoomIsNotAvailable() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        room.bookRoom(
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );

        BookingPeriod overlappingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 11, 0),
            LocalDateTime.of(2025, 10, 17, 13, 0)
        );

        // When
        boolean isAvailable = room.isAvailable(overlappingPeriod);

        // Then
        assertFalse(isAvailable);
    }

    @Test
    void shouldReturnTrueWhenPeriodDoesNotOverlap() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        room.bookRoom(
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );

        BookingPeriod nonOverlappingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 12, 0),
            LocalDateTime.of(2025, 10, 17, 14, 0)
        );

        // When
        boolean isAvailable = room.isAvailable(nonOverlappingPeriod);

        // Then
        assertTrue(isAvailable);
    }
}
