package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.Booking;
import org.jmolecules.ddd.annotation.Service;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * Use case for listing all bookings.
 * Retrieves all bookings sorted by start time.
 */
@Service
@Component
@Transactional(readOnly = true)
public class ListBookingsUseCase {

    private final BookingRepository bookingRepository;

    public ListBookingsUseCase(BookingRepository bookingRepository) {
        this.bookingRepository = Objects.requireNonNull(bookingRepository, "BookingRepository must not be null");
    }

    /**
     * Lists all bookings sorted by start time (earliest first).
     *
     * @return a list of all bookings sorted chronologically
     */
    public List<Booking> listAllBookings() {
        return bookingRepository.findAll().stream()
            .sorted(Comparator.comparing(booking -> booking.period().startTime()))
            .toList();
    }
}
