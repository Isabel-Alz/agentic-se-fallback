package com.innoq.calvin.infrastructure.web.booking;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * DTO for booking a room request.
 */
public record BookRoomRequest(
    @NotBlank(message = "Employee ID is required")
    String employeeId,

    @NotNull(message = "Start time is required")
    LocalDateTime startTime,

    @NotNull(message = "End time is required")
    LocalDateTime endTime,

    @NotBlank(message = "Meeting title is required")
    String meetingTitle
) {
}
