package com.innoq.calvin.infrastructure.web.booking;

import java.time.LocalDateTime;

/**
 * DTO for booking a room request.
 */
public record BookRoomRequest(
    String employeeId,
    LocalDateTime startTime,
    LocalDateTime endTime
) {
}
