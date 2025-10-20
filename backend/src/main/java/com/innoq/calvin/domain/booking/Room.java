package com.innoq.calvin.domain.booking;

import org.jmolecules.ddd.annotation.AggregateRoot;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

import java.util.Objects;
import java.util.Set;

@AggregateRoot
public class Room {

    @Id
    private final RoomId id;

    @Version
    private int version;

    private Room(RoomId id) {
        this.id = Objects.requireNonNull(id, "Room ID must not be null");
    }

    /**
     * Factory method to create a new room.
     *
     * @param id the unique identifier for the room
     * @return a new Room instance
     */
    public static Room create(RoomId id) {
        return new Room(id);
    }

    /**
     * Validates if the room can be booked for the specified period.
     * Throws an exception if the room is already booked for an overlapping time period.
     *
     * @param existingBookings the current bookings for this room
     * @param period           the time period for the booking
     * @throws RoomNotAvailableException if the room is not available for the requested period
     */
    public void validateAvailability(Set<Booking> existingBookings, BookingPeriod period) {
        Objects.requireNonNull(existingBookings, "Existing bookings must not be null");
        Objects.requireNonNull(period, "Booking period must not be null");

        if (!isAvailable(existingBookings, period)) {
            throw new RoomNotAvailableException(this.id, period);
        }
    }

    /**
     * Checks if the room is available for the given period.
     * The room is available if no existing bookings overlap with the requested period.
     *
     * @param existingBookings the current bookings for this room
     * @param requestedPeriod  the period to check
     * @return true if the room is available, false otherwise
     */
    public boolean isAvailable(Set<Booking> existingBookings, BookingPeriod requestedPeriod) {
        Objects.requireNonNull(existingBookings, "Existing bookings must not be null");
        Objects.requireNonNull(requestedPeriod, "Requested period must not be null");

        return existingBookings.stream()
            .noneMatch(booking -> booking.period().overlapsWith(requestedPeriod));
    }

    public RoomId getId() {
        return id;
    }
}
