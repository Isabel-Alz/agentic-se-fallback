package com.innoq.calvin.domain.booking;

/**
 * Exception thrown when a room is not available for the requested booking period.
 * This occurs when there's a conflict with existing bookings (Doppelbuchung).
 */
public class RoomNotAvailableException extends RuntimeException {

    private final RoomId roomId;
    private final BookingPeriod requestedPeriod;

    public RoomNotAvailableException(RoomId roomId, BookingPeriod requestedPeriod) {
        super(String.format(
            "Room '%s' is not available for the requested period from %s to %s",
            roomId.value(),
            requestedPeriod.startTime(),
            requestedPeriod.endTime()
        ));
        this.roomId = roomId;
        this.requestedPeriod = requestedPeriod;
    }

    public RoomId getRoomId() {
        return roomId;
    }

    public BookingPeriod getRequestedPeriod() {
        return requestedPeriod;
    }
}
