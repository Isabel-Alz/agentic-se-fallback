package com.innoq.calvin.domain.booking;

import org.jmolecules.ddd.annotation.AggregateRoot;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@AggregateRoot
@Table("room")
public class Room {

    @Id
    private final RoomId id;

    private final String name;

    private final List<Booking> bookings;

    private Room(RoomId id, String name, List<Booking> bookings) {
        this.id = Objects.requireNonNull(id, "Room ID must not be null");
        this.name = Objects.requireNonNull(name, "Room name must not be null");
        this.bookings = new ArrayList<>(bookings);
    }

    /**
     * Factory method to create a new room without any bookings.
     *
     * @param id   the unique identifier for the room
     * @param name the name of the room
     * @return a new Room instance
     */
    public static Room create(RoomId id, String name) {
        return new Room(id, name, new ArrayList<>());
    }

    /**
     * Books the room for the specified employee and period.
     * Checks for availability and throws an exception if the room is already booked
     * for an overlapping time period.
     *
     * @param employeeId the ID of the employee making the booking
     * @param period     the time period for the booking
     * @return the ID of the newly created booking
     * @throws RoomNotAvailableException if the room is not available for the requested period
     */
    public UUID bookRoom(EmployeeId employeeId, BookingPeriod period) {
        Objects.requireNonNull(employeeId, "Employee ID must not be null");
        Objects.requireNonNull(period, "Booking period must not be null");

        // Check availability
        if (!isAvailable(period)) {
            throw new RoomNotAvailableException(this.id, period);
        }

        // Create new booking
        UUID bookingId = UUID.randomUUID();
        Booking newBooking = new Booking(bookingId, employeeId, period);
        bookings.add(newBooking);

        return bookingId;
    }

    /**
     * Checks if the room is available for the given period.
     * The room is available if no existing bookings overlap with the requested period.
     *
     * @param requestedPeriod the period to check
     * @return true if the room is available, false otherwise
     */
    private boolean isAvailable(BookingPeriod requestedPeriod) {
        return bookings.stream()
            .noneMatch(booking -> booking.period().overlapsWith(requestedPeriod));
    }

    public RoomId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }
}
