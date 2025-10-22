package com.innoq.calvin.domain.booking;

import lombok.With;
import org.jmolecules.ddd.annotation.ValueObject;

@ValueObject
@With(lombok.AccessLevel.PRIVATE)
public record RoomId(String value) {

    public RoomId {
        value = value.trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException("Room ID must not be empty");
        }
    }
}
