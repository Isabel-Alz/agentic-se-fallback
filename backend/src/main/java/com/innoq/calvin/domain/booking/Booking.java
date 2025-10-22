package com.innoq.calvin.domain.booking;

import java.util.UUID;

import org.jmolecules.ddd.annotation.Entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Embedded;

import lombok.With;

@Entity
@With(lombok.AccessLevel.PRIVATE)
public record Booking(
    @Id UUID id,
    EmployeeId employeeId,
    @Embedded.Nullable BookingPeriod period
) {
}
