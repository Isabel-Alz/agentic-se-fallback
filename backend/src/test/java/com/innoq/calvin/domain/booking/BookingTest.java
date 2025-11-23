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
        String meetingTitle = "Team Sync";

        // When
        Booking booking = new Booking(id, roomId, employeeId, period, meetingTitle, 0);

        // Then
        assertEquals(id, booking.id());
        assertEquals(roomId, booking.roomId());
        assertEquals(employeeId, booking.employeeId());
        assertEquals(period, booking.period());
        assertEquals("Team Sync", booking.meetingTitle());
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
        String meetingTitle = "Sprint Planning";

        // When
        Booking booking = Booking.create(roomId, employeeId, period, meetingTitle);

        // Then
        assertNotNull(booking.id());
        assertEquals(roomId, booking.roomId());
        assertEquals(employeeId, booking.employeeId());
        assertEquals(period, booking.period());
        assertEquals("Sprint Planning", booking.meetingTitle());
        assertEquals(0, booking.version());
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
            ),
            "Code Review"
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
            period,
            "Team Meeting"
        );

        // When
        BookingPeriod result = booking.period();

        // Then
        assertEquals(period, result);
    }

    @Test
    void shouldTrimMeetingTitleWhitespace() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-torben");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );
        String meetingTitleWithWhitespace = "  Sprint Planning  ";

        // When
        Booking booking = Booking.create(roomId, employeeId, period, meetingTitleWithWhitespace);

        // Then
        assertEquals("Sprint Planning", booking.meetingTitle());
    }

    @Test
    void shouldProvideAccessToMeetingTitle() {
        // Given
        Booking booking = Booking.create(
            new RoomId("meeting-room-1"),
            new EmployeeId("emp-max"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            ),
            "Daily Standup"
        );

        // When
        String result = booking.meetingTitle();

        // Then
        assertEquals("Daily Standup", result);
    }
}
