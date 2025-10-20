package com.innoq.calvin.domain.booking;

import lombok.With;
import org.jmolecules.ddd.annotation.ValueObject;

import java.util.Objects;

@ValueObject
@With(lombok.AccessLevel.PRIVATE)
public record RoomId(String value) {

    public RoomId {
        Objects.requireNonNull(value, "Room ID must not be null");

        value = value.trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException("Room ID must not be empty");
        }
    }
}
