package com.innoq.calvin.infrastructure.web.booking;

import com.innoq.calvin.application.booking.ListBookingsUseCase;
import com.innoq.calvin.domain.booking.Booking;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for booking operations.
 */
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final ListBookingsUseCase listBookingsUseCase;

    public BookingController(ListBookingsUseCase listBookingsUseCase) {
        this.listBookingsUseCase = listBookingsUseCase;
    }

    /**
     * Lists all bookings sorted by start time.
     *
     * @return a list of all bookings
     */
    @GetMapping
    public ResponseEntity<List<BookingListResponse>> listBookings() {
        List<Booking> bookings = listBookingsUseCase.listAllBookings();

        List<BookingListResponse> response = bookings.stream()
            .map(booking -> new BookingListResponse(
                booking.id().value(),
                booking.roomId().value(),
                booking.employeeId().value(),
                booking.period().startTime(),
                booking.period().endTime(),
                booking.meetingTitle()
            ))
            .toList();

        return ResponseEntity.ok(response);
    }
}
