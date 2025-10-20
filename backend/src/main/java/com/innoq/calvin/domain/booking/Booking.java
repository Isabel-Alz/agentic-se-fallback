package com.innoq.calvin.domain.booking;

import java.util.Objects;
import java.util.UUID;

import org.jmolecules.ddd.annotation.Entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Embedded;
import org.springframework.lang.NonNull;

import lombok.With;

@Entity
@With(lombok.AccessLevel.PRIVATE)
public record Booking(
    @Id UUID id,
    @NonNull EmployeeId employeeId,
    @NonNull @Embedded.Nullable BookingPeriod period
) {

    public Booking {
        Objects.requireNonNull(id, "Booking ID must not be null");
        Objects.requireNonNull(employeeId, "Employee ID must not be null");
        Objects.requireNonNull(period, "Booking period must not be null");
    }
}
