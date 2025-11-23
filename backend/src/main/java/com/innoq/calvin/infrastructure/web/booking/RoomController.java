package com.innoq.calvin.infrastructure.web.booking;

import com.innoq.calvin.application.booking.BookRoomUseCase;
import com.innoq.calvin.application.booking.CheckRoomAvailabilityUseCase;
import com.innoq.calvin.domain.booking.BookingId;
import com.innoq.calvin.domain.booking.BookingPeriod;
import com.innoq.calvin.domain.booking.EmployeeId;
import com.innoq.calvin.domain.booking.RoomId;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * REST controller for room operations.
 */
@RestController
@RequestMapping("/api/rooms")
@Validated
public class RoomController {

    private final BookRoomUseCase bookRoomUseCase;
    private final CheckRoomAvailabilityUseCase checkRoomAvailabilityUseCase;

    public RoomController(
        BookRoomUseCase bookRoomUseCase,
        CheckRoomAvailabilityUseCase checkRoomAvailabilityUseCase
    ) {
        this.bookRoomUseCase = bookRoomUseCase;
        this.checkRoomAvailabilityUseCase = checkRoomAvailabilityUseCase;
    }

    /**
     * Books a room for a specific employee and time period.
     *
     * @param roomId  the ID of the room to book
     * @param request the booking request containing employee ID, time period, and meeting title
     * @return the booking response with booking details
     */
    @PostMapping("/{roomId}/book")
    public ResponseEntity<BookingResponse> book(
        @PathVariable String roomId,
        @Valid @RequestBody BookRoomRequest request
    ) {
        // Create domain objects
        RoomId domainRoomId = new RoomId(roomId);
        EmployeeId employeeId = new EmployeeId(request.employeeId());
        BookingPeriod period = new BookingPeriod(request.startTime(), request.endTime());

        // Execute use case
        BookingId bookingId = bookRoomUseCase.bookRoom(domainRoomId, employeeId, period, request.meetingTitle());

        // Create response
        BookingResponse response = new BookingResponse(
            bookingId.value(),
            roomId,
            request.employeeId(),
            request.startTime(),
            request.endTime(),
            request.meetingTitle(),
            "CONFIRMED"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Checks the availability of a room for a specific time period.
     *
     * @param roomId    the ID of the room to check
     * @param startTime the start time of the requested period (must not be null)
     * @param endTime   the end time of the requested period (must not be null)
     * @return the availability response with room status
     */
    @GetMapping("/{roomId}/availability")
    public ResponseEntity<RoomAvailabilityResponse> checkAvailability(
        @PathVariable String roomId,
        @RequestParam @NotNull(message = "startTime must not be null") LocalDateTime startTime,
        @RequestParam @NotNull(message = "endTime must not be null") LocalDateTime endTime
    ) {
        // Create domain objects
        RoomId domainRoomId = new RoomId(roomId);
        BookingPeriod period = new BookingPeriod(startTime, endTime);

        // Execute use case
        boolean isAvailable = checkRoomAvailabilityUseCase.checkAvailability(domainRoomId, period);

        // Create response
        RoomAvailabilityResponse response = new RoomAvailabilityResponse(
            roomId,
            new RoomAvailabilityResponse.Period(startTime, endTime),
            isAvailable ? AvailabilityStatus.AVAILABLE : AvailabilityStatus.UNAVAILABLE
        );

        return ResponseEntity.ok(response);
    }

}
