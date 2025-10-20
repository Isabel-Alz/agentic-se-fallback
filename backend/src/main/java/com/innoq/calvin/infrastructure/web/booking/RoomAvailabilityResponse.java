package com.innoq.calvin.infrastructure.web.booking;

import java.time.LocalDateTime;

/**
 * DTO for room availability response.
 */
public record RoomAvailabilityResponse(
    String roomId,
    Period period,
    AvailabilityStatus availabilityStatus
) {
    /**
     * Nested record for the time period.
     */
    public record Period(
        LocalDateTime startTime,
        LocalDateTime endTime
    ) {
    }
}
