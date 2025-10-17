package com.innoq.calvin.domain.booking;

import lombok.With;
import org.jmolecules.ddd.annotation.ValueObject;

import java.time.LocalDateTime;
import java.util.Objects;

@ValueObject
@With(lombok.AccessLevel.PRIVATE)
public record BookingPeriod(LocalDateTime start, LocalDateTime end) {

    public BookingPeriod {
        Objects.requireNonNull(start, "Start time must not be null");
        Objects.requireNonNull(end, "End time must not be null");

        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("End time must be after start time");
        }
    }

    /**
     * Checks if this booking period overlaps with another booking period.
     * Two periods overlap if one starts before the other ends.
     *
     * @param other the other booking period to check against
     * @return true if the periods overlap, false otherwise
     */
    public boolean overlapsWith(BookingPeriod other) {
        Objects.requireNonNull(other, "Other booking period must not be null");

        // Periods overlap if one starts before the other ends
        return this.start.isBefore(other.end) && other.start.isBefore(this.end);
    }
}
