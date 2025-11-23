package com.innoq.calvin.infrastructure.web.booking;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Response DTO for a booking in the list view.
 * Contains essential information about a booking for display purposes.
 */
public record BookingListResponse(
    UUID bookingId,
    String roomId,
    String employeeId,
    LocalDateTime startTime,
    LocalDateTime endTime,
    String meetingTitle
) {
}
