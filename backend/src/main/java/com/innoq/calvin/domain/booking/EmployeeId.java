package com.innoq.calvin.domain.booking;

import lombok.With;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.Objects;

@ValueObject
@With(lombok.AccessLevel.PRIVATE)
public record EmployeeId(String value) {

    public EmployeeId {
        Objects.requireNonNull(value, "Employee ID must not be null");

        value = value.trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException("Employee ID must not be empty");
        }
    }
}
