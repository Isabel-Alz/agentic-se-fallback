package com.innoq.calvin.domain.booking;

import java.util.Objects;

import org.jmolecules.ddd.annotation.AggregateRoot;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Embedded;
import org.springframework.lang.NonNull;

import lombok.With;

@AggregateRoot
@With(lombok.AccessLevel.PRIVATE)
public record Booking(
    @Id BookingId id,
    @NonNull RoomId roomId,
    @NonNull EmployeeId employeeId,
    @NonNull @Embedded.Nullable BookingPeriod period,
    @Version int version
) {

    public Booking {
        Objects.requireNonNull(id, "Booking ID must not be null");
        Objects.requireNonNull(roomId, "Room ID must not be null");
        Objects.requireNonNull(employeeId, "Employee ID must not be null");
        Objects.requireNonNull(period, "Booking period must not be null");
    }

    /**
     * Factory method to create a new booking.
     *
     * @param roomId     the ID of the room being booked
     * @param employeeId the ID of the employee making the booking
     * @param period     the time period for the booking
     * @return a new Booking instance
     */
    public static Booking create(RoomId roomId, EmployeeId employeeId, BookingPeriod period) {
        return new Booking(
            BookingId.generate(),
            roomId,
            employeeId,
            period,
            0
        );
    }
}
