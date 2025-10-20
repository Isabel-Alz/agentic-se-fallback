package com.innoq.calvin.domain.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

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
    }

    @Test
    void shouldBookRoomWhenAvailable() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        Booking booking = room.bookRoom(existingBookings, employeeId, period);

        // Then
        assertNotNull(booking);
        assertNotNull(booking.id());
        assertEquals(employeeId, booking.employeeId());
        assertEquals(period, booking.period());
        assertEquals(room.getId(), booking.roomId());
    }

    @Test
    void shouldThrowExceptionWhenRoomNotAvailable() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();

        // First booking
        Booking firstBooking = Booking.create(
            room.getId(),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );
        existingBookings.add(firstBooking);

        // Overlapping booking attempt
        EmployeeId employeeId = new EmployeeId("emp-max");
        BookingPeriod overlappingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 11, 0),
            LocalDateTime.of(2025, 10, 17, 13, 0)
        );

        // When & Then
        assertThrows(
            RoomNotAvailableException.class,
            () -> room.bookRoom(existingBookings, employeeId, overlappingPeriod)
        );
    }

    @Test
    void shouldAllowBookingWhenPeriodsDoNotOverlap() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();

        // First booking
        Booking firstBooking = Booking.create(
            room.getId(),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );
        existingBookings.add(firstBooking);

        // Non-overlapping booking
        EmployeeId employeeId = new EmployeeId("emp-max");
        BookingPeriod nonOverlappingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 12, 0),
            LocalDateTime.of(2025, 10, 17, 14, 0)
        );

        // When
        Booking booking = room.bookRoom(existingBookings, employeeId, nonOverlappingPeriod);

        // Then
        assertNotNull(booking);
    }

    @Test
    void shouldDetectOverlapWhenNewBookingContainsExisting() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();

        // First booking
        Booking firstBooking = Booking.create(
            room.getId(),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );
        existingBookings.add(firstBooking);

        // Larger overlapping booking attempt
        EmployeeId employeeId = new EmployeeId("emp-max");
        BookingPeriod containingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 9, 0),
            LocalDateTime.of(2025, 10, 17, 14, 0)
        );

        // When & Then
        assertThrows(
            RoomNotAvailableException.class,
            () -> room.bookRoom(existingBookings, employeeId, containingPeriod)
        );
    }

    @Test
    void shouldDetectOverlapWhenNewBookingIsContainedInExisting() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();

        // First larger booking
        Booking firstBooking = Booking.create(
            room.getId(),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 9, 0),
                LocalDateTime.of(2025, 10, 17, 14, 0)
            )
        );
        existingBookings.add(firstBooking);

        // Smaller contained booking attempt
        EmployeeId employeeId = new EmployeeId("emp-max");
        BookingPeriod containedPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(
            RoomNotAvailableException.class,
            () -> room.bookRoom(existingBookings, employeeId, containedPeriod)
        );
    }

    @Test
    void shouldCheckAvailabilityWithEmptyBookings() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        boolean available = room.isAvailable(existingBookings, period);

        // Then
        assertTrue(available);
    }

    @Test
    void shouldCheckAvailabilityWithNonOverlappingBookings() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();

        Booking existingBooking = Booking.create(
            room.getId(),
            new EmployeeId("emp-anna"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 8, 0),
                LocalDateTime.of(2025, 10, 17, 10, 0)
            )
        );
        existingBookings.add(existingBooking);

        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        boolean available = room.isAvailable(existingBookings, period);

        // Then
        assertTrue(available);
    }

    @Test
    void shouldRejectNullExistingBookings() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(NullPointerException.class, () -> room.bookRoom(null, employeeId, period));
    }

    @Test
    void shouldRejectNullEmployeeId() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertThrows(NullPointerException.class, () -> room.bookRoom(existingBookings, null, period));
    }

    @Test
    void shouldRejectNullPeriod() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();
        EmployeeId employeeId = new EmployeeId("emp-torben");

        // When & Then
        assertThrows(NullPointerException.class, () -> room.bookRoom(existingBookings, employeeId, null));
    }

    @Test
    void shouldReturnTrueWhenRoomIsAvailableWithEmptyBookings() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();
        BookingPeriod requestedPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When
        boolean isAvailable = room.isAvailable(existingBookings, requestedPeriod);

        // Then
        assertTrue(isAvailable);
    }

    @Test
    void shouldReturnFalseWhenRoomIsNotAvailableDueToExistingBooking() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();

        Booking existingBooking = Booking.create(
            room.getId(),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );
        existingBookings.add(existingBooking);

        BookingPeriod overlappingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 11, 0),
            LocalDateTime.of(2025, 10, 17, 13, 0)
        );

        // When
        boolean isAvailable = room.isAvailable(existingBookings, overlappingPeriod);

        // Then
        assertFalse(isAvailable);
    }

    @Test
    void shouldReturnTrueWhenPeriodDoesNotOverlapWithExistingBooking() {
        // Given
        Room room = Room.create(new RoomId("meeting-room-1"));
        Set<Booking> existingBookings = new HashSet<>();

        Booking existingBooking = Booking.create(
            room.getId(),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )
        );
        existingBookings.add(existingBooking);

        BookingPeriod nonOverlappingPeriod = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 12, 0),
            LocalDateTime.of(2025, 10, 17, 14, 0)
        );

        // When
        boolean isAvailable = room.isAvailable(existingBookings, nonOverlappingPeriod);

        // Then
        assertTrue(isAvailable);
    }
}
