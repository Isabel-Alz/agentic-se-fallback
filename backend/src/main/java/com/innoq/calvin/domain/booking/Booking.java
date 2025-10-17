package com.innoq.calvin.domain.booking;

import lombok.With;
import org.jmolecules.ddd.annotation.Entity;

import java.util.Objects;
import java.util.UUID;

@Entity
@With(lombok.AccessLevel.PRIVATE)
public record Booking(
    UUID id,
    EmployeeId employeeId,
    BookingPeriod period
) {

    public Booking {
        Objects.requireNonNull(id, "Booking ID must not be null");
        Objects.requireNonNull(employeeId, "Employee ID must not be null");
        Objects.requireNonNull(period, "Booking period must not be null");
    }
}
