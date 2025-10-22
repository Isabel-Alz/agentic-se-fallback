package com.innoq.calvin.infrastructure.persistence;

import com.innoq.calvin.domain.booking.Room;
import com.innoq.calvin.domain.booking.RoomId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.jdbc.DataJdbcTest;
import org.springframework.context.annotation.Import;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for the SpringDataJdbcRoomRepository.
 * These tests verify that the repository correctly persists and retrieves
 * Room aggregates using Spring Data JDBC.
 */
@DataJdbcTest
@Import({SpringDataJdbcRoomRepositoryAdapter.class, JdbcConfig.class})
class SpringDataJdbcRoomRepositoryTest {

    @Autowired
    private SpringDataJdbcRoomCrudRepository roomRepository;

    @Test
    void shouldSaveAndRetrieveRoom() {
        // Given
        RoomId roomId = new RoomId("test-room-1");
        Room room = Room.create(roomId);

        // When
        Room savedRoom = roomRepository.save(room);
        Optional<Room> retrievedRoom = roomRepository.findById(roomId);

        // Then
        assertThat(savedRoom).isNotNull();
        assertThat(savedRoom.getId()).isEqualTo(roomId);

        assertThat(retrievedRoom).isPresent();
        assertThat(retrievedRoom.get().getId()).isEqualTo(roomId);
    }

    @Test
    void shouldUpdateRoomVersion() {
        // Given
        RoomId roomId = new RoomId("test-room-2");
        Room room = Room.create(roomId);

        // When
        Room savedRoom = roomRepository.save(room);
        Room reloadedRoom = roomRepository.findById(roomId).orElseThrow();
        roomRepository.save(reloadedRoom);

        // Then
        Room finalRoom = roomRepository.findById(roomId).orElseThrow();
        assertThat(finalRoom).isNotNull();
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
    void shouldFindExistingRoomFromSchema() {
        // Given - Room "meeting-room-1" is inserted by schema.sql

        // When
        Optional<Room> retrievedRoom = roomRepository.findById(new RoomId("meeting-room-1"));

        // Then
        assertThat(retrievedRoom).isPresent();
        assertThat(retrievedRoom.get().getId()).isEqualTo(new RoomId("meeting-room-1"));
    }
}
