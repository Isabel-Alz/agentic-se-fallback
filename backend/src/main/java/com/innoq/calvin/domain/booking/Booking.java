package com.innoq.calvin.domain.booking;

import org.jmolecules.ddd.annotation.AggregateRoot;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Embedded;

import lombok.With;

@AggregateRoot
@With(lombok.AccessLevel.PRIVATE)
public record Booking(
    @Id BookingId id,
    RoomId roomId,
    EmployeeId employeeId,
    @Embedded.Nullable BookingPeriod period,
    @Version int version
) {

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
