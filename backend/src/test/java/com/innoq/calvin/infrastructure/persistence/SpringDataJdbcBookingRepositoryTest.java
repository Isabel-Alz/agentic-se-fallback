package com.innoq.calvin.infrastructure.persistence;

import com.innoq.calvin.domain.booking.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.jdbc.DataJdbcTest;
import org.springframework.context.annotation.Import;

import java.time.LocalDateTime;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the SpringDataJdbcBookingRepository.
 * These tests verify that the repository correctly persists and retrieves
 * Booking aggregates using Spring Data JDBC.
 */
@DataJdbcTest
@Import({SpringDataJdbcBookingRepositoryAdapter.class, SpringDataJdbcRoomRepositoryAdapter.class, JdbcConfig.class})
class SpringDataJdbcBookingRepositoryTest {

    @Autowired
    private SpringDataJdbcBookingCrudRepository bookingRepository;

    @Autowired
    private SpringDataJdbcRoomCrudRepository roomRepository;

    @BeforeEach
    void setUp() {
        // Create rooms that tests will use
        roomRepository.save(Room.create(new RoomId("meeting-room-1")));
        roomRepository.save(Room.create(new RoomId("meeting-room-2")));
    }

    @Test
    void shouldSaveBooking() {
        // Given
        RoomId roomId = new RoomId("meeting-room-1");
        EmployeeId employeeId = new EmployeeId("emp-alice");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 9, 0),
            LocalDateTime.of(2025, 10, 17, 10, 0)
        );

        Booking booking = Booking.create(roomId, employeeId, period, "Test Meeting");

        // When
        Booking savedBooking = bookingRepository.save(booking);

        // Then
        assertThat(savedBooking).isNotNull();
        assertThat(savedBooking.id()).isNotNull();
        assertThat(savedBooking.roomId()).isEqualTo(roomId);
        assertThat(savedBooking.employeeId()).isEqualTo(employeeId);
        assertThat(savedBooking.period()).isEqualTo(period);
    }

    @Test
    void shouldFindBookingsByRoomId() {
        // Given
        RoomId roomId1 = new RoomId("meeting-room-1");
        RoomId roomId2 = new RoomId("meeting-room-2");

        Booking booking1 = Booking.create(
            roomId1,
            new EmployeeId("emp-alice"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 9, 0),
                LocalDateTime.of(2025, 10, 17, 10, 0)
            ),
            "Morning Meeting"
        );

        Booking booking2 = Booking.create(
            roomId1,
            new EmployeeId("emp-bob"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 14, 0),
                LocalDateTime.of(2025, 10, 17, 15, 0)
            ),
            "Afternoon Meeting"
        );

        Booking booking3 = Booking.create(
            roomId2,
            new EmployeeId("emp-charlie"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 16, 0),
                LocalDateTime.of(2025, 10, 17, 17, 0)
            ),
            "Evening Meeting"
        );

        bookingRepository.save(booking1);
        bookingRepository.save(booking2);
        bookingRepository.save(booking3);

        // When
        Set<Booking> room1Bookings = bookingRepository.findByRoomId(roomId1);
        Set<Booking> room2Bookings = bookingRepository.findByRoomId(roomId2);

        // Then
        assertThat(room1Bookings).hasSize(2);
        assertThat(room1Bookings).extracting(Booking::employeeId)
            .containsExactlyInAnyOrder(
                new EmployeeId("emp-alice"),
                new EmployeeId("emp-bob")
            );

        assertThat(room2Bookings).hasSize(1);
        assertThat(room2Bookings.iterator().next().employeeId())
            .isEqualTo(new EmployeeId("emp-charlie"));
    }

    @Test
    void shouldFindAllBookings() {
        // Given
        Booking booking1 = Booking.create(
            new RoomId("meeting-room-1"),
            new EmployeeId("emp-alice"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 9, 0),
                LocalDateTime.of(2025, 10, 17, 10, 0)
            ),
            "First Meeting"
        );

        Booking booking2 = Booking.create(
            new RoomId("meeting-room-2"),
            new EmployeeId("emp-bob"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 18, 14, 0),
                LocalDateTime.of(2025, 10, 18, 15, 0)
            ),
            "Second Meeting"
        );

        bookingRepository.save(booking1);
        bookingRepository.save(booking2);

        // When
        Iterable<Booking> allBookings = bookingRepository.findAll();

        // Then
        assertThat(allBookings).hasSize(2);
    }

    @Test
    void shouldUpdateBookingVersion() {
        // Given
        Booking booking = Booking.create(
            new RoomId("meeting-room-1"),
            new EmployeeId("emp-alice"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 9, 0),
                LocalDateTime.of(2025, 10, 17, 10, 0)
            ),
            "Version Test Meeting"
        );

        Booking savedBooking = bookingRepository.save(booking);
        int initialVersion = savedBooking.version();

        // When - Save again to trigger version increment
        Booking resavedBooking = bookingRepository.save(savedBooking);

        // Then
        assertThat(resavedBooking.version()).isGreaterThan(initialVersion);
    }
}
