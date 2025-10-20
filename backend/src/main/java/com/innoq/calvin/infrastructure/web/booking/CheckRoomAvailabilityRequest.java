package com.innoq.calvin.infrastructure.web.booking;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * DTO for checking room availability request.
 * Used to validate query parameters for the availability check endpoint.
 */
public record CheckRoomAvailabilityRequest(
    @NotNull(message = "Start time is required")
    LocalDateTime startTime,

    @NotNull(message = "End time is required")
    LocalDateTime endTime
) {
}
