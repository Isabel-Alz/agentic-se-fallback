package com.innoq.calvin.domain.booking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomIdTest {

    @Test
    void shouldCreateValidRoomId() {
        // Given
        String value = "meeting-room-1";

        // When
        RoomId roomId = new RoomId(value);

        // Then
        assertEquals(value, roomId.value());
    }

    @Test
    void shouldRejectNullValue() {
        // When & Then
        assertThrows(NullPointerException.class, () -> new RoomId(null));
    }

    @Test
    void shouldRejectEmptyValue() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> new RoomId(""));
    }

    @Test
    void shouldRejectBlankValue() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> new RoomId("   "));
    }

    @Test
    void shouldTrimValue() {
        // Given
        String value = "  meeting-room-1  ";

        // When
        RoomId roomId = new RoomId(value);

        // Then
        assertEquals("meeting-room-1", roomId.value());
    }
}
