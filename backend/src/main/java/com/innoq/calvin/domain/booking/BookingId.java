package com.innoq.calvin.domain.booking;

import lombok.With;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.Objects;
import java.util.UUID;

@ValueObject
@With(lombok.AccessLevel.PRIVATE)
public record BookingId(UUID value) {

    public BookingId {
        Objects.requireNonNull(value, "Booking ID must not be null");
    }

    public static BookingId generate() {
        return new BookingId(UUID.randomUUID());
    }
}
