package com.innoq.calvin.infrastructure.web.booking;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO for booking response.
 */
public record BookingResponse(
    UUID bookingId,
    String roomId,
    String employeeId,
    LocalDateTime startTime,
    LocalDateTime endTime,
    String meetingTitle,
    String status
) {
}
