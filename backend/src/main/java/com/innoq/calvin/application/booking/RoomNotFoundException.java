package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.RoomId;

/**
 * Exception thrown when a room cannot be found in the repository.
 */
public class RoomNotFoundException extends RuntimeException {

    private final RoomId roomId;

    public RoomNotFoundException(RoomId roomId) {
        super(String.format("Room with ID '%s' not found", roomId.value()));
        this.roomId = roomId;
    }

    public RoomId getRoomId() {
        return roomId;
    }
}
