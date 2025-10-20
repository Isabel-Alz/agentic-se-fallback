package com.innoq.calvin.domain.booking;

import lombok.With;
import org.jmolecules.ddd.annotation.ValueObject;

import java.time.LocalDateTime;
import java.util.Objects;

@ValueObject
@With(lombok.AccessLevel.PRIVATE)
public record BookingPeriod(
    LocalDateTime startTime,
    LocalDateTime endTime
) {

    public BookingPeriod {
        Objects.requireNonNull(startTime, "Start time must not be null");
        Objects.requireNonNull(endTime, "End time must not be null");

        if (!endTime.isAfter(startTime)) {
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
        return this.startTime.isBefore(other.endTime) && other.startTime.isBefore(this.endTime);
    }
}
