package com.innoq.calvin.infrastructure.persistence;

import com.innoq.calvin.domain.booking.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.jdbc.DataJdbcTest;
import org.springframework.context.annotation.Import;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the SpringDataJdbcRoomRepository.
 * These tests verify that the repository correctly persists and retrieves
 * Room aggregates with their associated Bookings using Spring Data JDBC.
 *
 * Note: Schema is managed by Flyway migrations, which are automatically applied.
 */
@DataJdbcTest
@Import({SpringDataJdbcRoomRepositoryAdapter.class, JdbcConfig.class})
class SpringDataJdbcRoomRepositoryTest {

    @Autowired
    private SpringDataJdbcRoomCrudRepository roomRepository;

    @Test
    void shouldSaveAndRetrieveRoomWithoutBookings() {
        // Given
        RoomId roomId = new RoomId("test-room-1");
        Room room = Room.create(roomId);

        // When
        Room savedRoom = roomRepository.save(room);
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);

        // Then
        assertThat(savedRoom).isNotNull();
        assertThat(savedRoom.getId()).isEqualTo(roomId);
        assertThat(savedRoom.getBookings()).isEmpty();

        assertThat(retrievedRoom).isPresent();
        assertThat(retrievedRoom.get().getId()).isEqualTo(roomId);
        assertThat(retrievedRoom.get().getBookings()).isEmpty();
    }

    @Test
    void shouldSaveAndRetrieveRoomWithSingleBooking() {
        // Given
        RoomId roomId = new RoomId("test-room-2");
        Room room = Room.create(roomId);

        EmployeeId employeeId = new EmployeeId("emp-alice");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 9, 0),
            LocalDateTime.of(2025, 10, 17, 10, 0)
        );

        // When
        UUID bookingId = room.bookRoom(employeeId, period);
        Room savedRoom = roomRepository.save(room);
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);

        // Then
        assertThat(retrievedRoom).isPresent();
        Room loadedRoom = retrievedRoom.get();

        assertThat(loadedRoom.getId()).isEqualTo(roomId);
        assertThat(loadedRoom.getBookings()).hasSize(1);

        Booking booking = loadedRoom.getBookings().iterator().next();
        assertThat(booking.id()).isEqualTo(bookingId);
        assertThat(booking.employeeId()).isEqualTo(employeeId);
        assertThat(booking.period()).isEqualTo(period);
    }

    @Test
    void shouldSaveAndRetrieveRoomWithMultipleBookings() {
        // Given
        RoomId roomId = new RoomId("test-room-3");
        Room room = Room.create(roomId);

        EmployeeId employee1 = new EmployeeId("emp-bob");
        BookingPeriod period1 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 9, 0),
            LocalDateTime.of(2025, 10, 17, 10, 0)
        );

        EmployeeId employee2 = new EmployeeId("emp-charlie");
        BookingPeriod period2 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 14, 0),
            LocalDateTime.of(2025, 10, 17, 15, 0)
        );

        EmployeeId employee3 = new EmployeeId("emp-diana");
        BookingPeriod period3 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 16, 0),
            LocalDateTime.of(2025, 10, 17, 17, 0)
        );

        // When
        UUID bookingId1 = room.bookRoom(employee1, period1);
        UUID bookingId2 = room.bookRoom(employee2, period2);
        UUID bookingId3 = room.bookRoom(employee3, period3);

        Room savedRoom = roomRepository.save(room);
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);

        // Then
        assertThat(retrievedRoom).isPresent();
        Room loadedRoom = retrievedRoom.get();

        assertThat(loadedRoom.getBookings()).hasSize(3);

        // Verify all bookings were persisted correctly
        assertThat(loadedRoom.getBookings())
            .extracting(Booking::id)
            .containsExactlyInAnyOrder(bookingId1, bookingId2, bookingId3);

        assertThat(loadedRoom.getBookings())
            .extracting(Booking::employeeId)
            .containsExactlyInAnyOrder(employee1, employee2, employee3);
    }

    @Test
    void shouldUpdateRoomWithNewBooking() {
        // Given - Save room with one booking
        RoomId roomId = new RoomId("test-room-4");
        Room room = Room.create(roomId);

        EmployeeId employee1 = new EmployeeId("emp-eve");
        BookingPeriod period1 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 9, 0),
            LocalDateTime.of(2025, 10, 17, 10, 0)
        );

        room.bookRoom(employee1, period1);
        roomRepository.save(room);

        // When - Retrieve room, add another booking, and save again
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);
        assertThat(retrievedRoom).isPresent();

        Room loadedRoom = retrievedRoom.get();
        EmployeeId employee2 = new EmployeeId("emp-frank");
        BookingPeriod period2 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 14, 0),
            LocalDateTime.of(2025, 10, 17, 15, 0)
        );

        UUID bookingId2 = loadedRoom.bookRoom(employee2, period2);
        roomRepository.save(loadedRoom);

        // Then - Verify both bookings are persisted
        Optional<Room> updatedRoom = roomRepository.findById(roomId);
        assertThat(updatedRoom).isPresent();
        assertThat(updatedRoom.get().getBookings()).hasSize(2);
    }

    @Test
    void shouldReturnEmptyWhenRoomNotFound() {
        // Given
        RoomId nonExistentRoomId = new RoomId("non-existent-room");

        // When
        Optional<Room> retrievedRoom = roomRepository.findById(nonExistentRoomId);

        // Then
        assertThat(retrievedRoom).isEmpty();
    }

    @Test
    void shouldPersistRoomIdValueObject() {
        // Given
        RoomId roomId = new RoomId("value-object-test-room");
        Room room = Room.create(roomId);

        // When
        roomRepository.save(room);
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);

        // Then
        assertThat(retrievedRoom).isPresent();
        assertThat(retrievedRoom.get().getId()).isInstanceOf(RoomId.class);
        assertThat(retrievedRoom.get().getId().value()).isEqualTo("value-object-test-room");
    }

    @Test
    void shouldPersistEmployeeIdValueObject() {
        // Given
        RoomId roomId = new RoomId("employee-test-room");
        Room room = Room.create(roomId);

        EmployeeId employeeId = new EmployeeId("emp-test-123");
        BookingPeriod period = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 11, 0)
        );

        room.bookRoom(employeeId, period);

        // When
        roomRepository.save(room);
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);

        // Then
        assertThat(retrievedRoom).isPresent();
        Room loadedRoom = retrievedRoom.get();
        assertThat(loadedRoom.getBookings()).hasSize(1);

        Booking booking = loadedRoom.getBookings().iterator().next();
        assertThat(booking.employeeId()).isInstanceOf(EmployeeId.class);
        assertThat(booking.employeeId().value()).isEqualTo("emp-test-123");
    }

    @Test
    void shouldPersistBookingPeriodValueObject() {
        // Given
        RoomId roomId = new RoomId("period-test-room");
        Room room = Room.create(roomId);

        EmployeeId employeeId = new EmployeeId("emp-period-test");
        LocalDateTime startTime = LocalDateTime.of(2025, 10, 17, 13, 30);
        LocalDateTime endTime = LocalDateTime.of(2025, 10, 17, 14, 45);
        BookingPeriod period = new BookingPeriod(startTime, endTime);

        room.bookRoom(employeeId, period);

        // When
        roomRepository.save(room);
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);

        // Then
        assertThat(retrievedRoom).isPresent();
        Room loadedRoom = retrievedRoom.get();
        assertThat(loadedRoom.getBookings()).hasSize(1);

        Booking booking = loadedRoom.getBookings().iterator().next();
        assertThat(booking.period()).isInstanceOf(BookingPeriod.class);
        assertThat(booking.period().startTime()).isEqualTo(startTime);
        assertThat(booking.period().endTime()).isEqualTo(endTime);
    }

    @Test
    void shouldRetrieveExistingRoomFromMigrationScript() {
        // Given - Room from V1__create_room_and_booking_tables.sql
        RoomId existingRoomId = new RoomId("meeting-room-1");

        // When
        Optional<Room> retrievedRoom = roomRepository.findById(existingRoomId);

        // Then
        assertThat(retrievedRoom).isPresent();
        assertThat(retrievedRoom.get().getId()).isEqualTo(existingRoomId);
        assertThat(retrievedRoom.get().getBookings()).isEmpty();
    }

    @Test
    void shouldHandleRoomWithComplexBookingScenario() {
        // Given
        RoomId roomId = new RoomId("complex-test-room");
        Room room = Room.create(roomId);

        // Create multiple bookings throughout a day
        room.bookRoom(
            new EmployeeId("emp-morning-1"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 8, 0),
                LocalDateTime.of(2025, 10, 17, 9, 0)
            )
        );

        room.bookRoom(
            new EmployeeId("emp-morning-2"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 9, 30),
                LocalDateTime.of(2025, 10, 17, 10, 30)
            )
        );

        room.bookRoom(
            new EmployeeId("emp-afternoon"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 13, 0),
                LocalDateTime.of(2025, 10, 17, 17, 0)
            )
        );

        // When
        roomRepository.save(room);
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);

        // Then
        assertThat(retrievedRoom).isPresent();
        Room loadedRoom = retrievedRoom.get();

        assertThat(loadedRoom.getBookings()).hasSize(3);

        // Verify the bookings are properly loaded with all value objects intact
        loadedRoom.getBookings().forEach(booking -> {
            assertThat(booking.id()).isNotNull();
            assertThat(booking.employeeId()).isNotNull();
            assertThat(booking.period()).isNotNull();
            assertThat(booking.period().startTime()).isNotNull();
            assertThat(booking.period().endTime()).isNotNull();
            assertThat(booking.period().startTime()).isBefore(booking.period().endTime());
        });
    }
}
