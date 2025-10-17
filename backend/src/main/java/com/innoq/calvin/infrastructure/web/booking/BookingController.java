package com.innoq.calvin.infrastructure.web.booking;

import com.innoq.calvin.application.booking.BookRoomUseCase;
import com.innoq.calvin.domain.booking.BookingPeriod;
import com.innoq.calvin.domain.booking.EmployeeId;
import com.innoq.calvin.domain.booking.RoomId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.UUID;

/**
 * REST controller for room bookings.
 */
@RestController
@RequestMapping("/api/rooms")
public class BookingController {

    private final BookRoomUseCase bookRoomUseCase;

    public BookingController(BookRoomUseCase bookRoomUseCase) {
        this.bookRoomUseCase = Objects.requireNonNull(bookRoomUseCase, "BookRoomUseCase must not be null");
    }

    /**
     * Books a room for a specific employee and time period.
     *
     * @param roomId  the ID of the room to book
     * @param request the booking request containing employee ID and time period
     * @return the booking response with booking details
     */
    @PostMapping("/{roomId}/bookings")
    public ResponseEntity<BookingResponse> bookRoom(
        @PathVariable String roomId,
        @RequestBody BookRoomRequest request
    ) {
        // Validate request
        if (request.employeeId() == null || request.employeeId().isBlank()) {
            throw new IllegalArgumentException("Employee ID is required");
        }
        if (request.startTime() == null) {
            throw new IllegalArgumentException("Start time is required");
        }
        if (request.endTime() == null) {
            throw new IllegalArgumentException("End time is required");
        }

        // Create domain objects
        RoomId domainRoomId = new RoomId(roomId);
        EmployeeId employeeId = new EmployeeId(request.employeeId());
        BookingPeriod period = new BookingPeriod(request.startTime(), request.endTime());

        // Execute use case
        UUID bookingId = bookRoomUseCase.bookRoom(domainRoomId, employeeId, period);

        // Create response
        BookingResponse response = new BookingResponse(
            bookingId,
            roomId,
            request.employeeId(),
            request.startTime(),
            request.endTime(),
            "CONFIRMED"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
