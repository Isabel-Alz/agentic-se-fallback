package com.innoq.calvin.infrastructure.web.booking;

import com.innoq.calvin.application.booking.BookRoomUseCase;
import com.innoq.calvin.application.booking.ListBookingsUseCase;
import com.innoq.calvin.domain.booking.Booking;
import com.innoq.calvin.domain.booking.BookingId;
import com.innoq.calvin.domain.booking.BookingPeriod;
import com.innoq.calvin.domain.booking.EmployeeId;
import com.innoq.calvin.domain.booking.RoomId;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

/**
 * REST controller for room bookings.
 */
@RestController
public class BookingController {

    private final BookRoomUseCase bookRoomUseCase;
    private final ListBookingsUseCase listBookingsUseCase;

    public BookingController(BookRoomUseCase bookRoomUseCase, ListBookingsUseCase listBookingsUseCase) {
        this.bookRoomUseCase = Objects.requireNonNull(bookRoomUseCase, "BookRoomUseCase must not be null");
        this.listBookingsUseCase = Objects.requireNonNull(listBookingsUseCase, "ListBookingsUseCase must not be null");
    }

    /**
     * Books a room for a specific employee and time period.
     *
     * @param roomId  the ID of the room to book
     * @param request the booking request containing employee ID and time period
     * @return the booking response with booking details
     */
    @PostMapping("/api/rooms/{roomId}/bookings")
    public ResponseEntity<BookingResponse> bookRoom(
        @PathVariable String roomId,
        @Valid @RequestBody BookRoomRequest request
    ) {
        // Create domain objects
        RoomId domainRoomId = new RoomId(roomId);
        EmployeeId employeeId = new EmployeeId(request.employeeId());
        BookingPeriod period = new BookingPeriod(request.startTime(), request.endTime());

        // Execute use case
        BookingId bookingId = bookRoomUseCase.bookRoom(domainRoomId, employeeId, period);

        // Create response
        BookingResponse response = new BookingResponse(
            bookingId.value(),
            roomId,
            request.employeeId(),
            request.startTime(),
            request.endTime(),
            "CONFIRMED"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Lists all bookings sorted by start time.
     *
     * @return a list of all bookings
     */
    @GetMapping("/api/bookings")
    public ResponseEntity<List<BookingListResponse>> listBookings() {
        List<Booking> bookings = listBookingsUseCase.listAllBookings();

        List<BookingListResponse> response = bookings.stream()
            .map(booking -> new BookingListResponse(
                booking.id().value(),
                booking.roomId().value(),
                booking.employeeId().value(),
                booking.period().startTime(),
                booking.period().endTime()
            ))
            .toList();

        return ResponseEntity.ok(response);
    }
}
