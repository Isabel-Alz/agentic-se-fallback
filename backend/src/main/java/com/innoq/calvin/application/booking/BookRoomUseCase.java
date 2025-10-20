package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.*;
import org.jmolecules.ddd.annotation.Service;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Set;

/**
 * Use case for booking a room.
 * Orchestrates the booking process by loading the room, validating availability,
 * creating the booking, and persisting it.
 */
@Service
@Component
@Transactional
public class BookRoomUseCase {

    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public BookRoomUseCase(RoomRepository roomRepository, BookingRepository bookingRepository) {
        this.roomRepository = Objects.requireNonNull(roomRepository, "RoomRepository must not be null");
        this.bookingRepository = Objects.requireNonNull(bookingRepository, "BookingRepository must not be null");
    }

    /**
     * Books a room for a specific employee and time period.
     *
     * @param roomId     the ID of the room to book
     * @param employeeId the ID of the employee making the booking
     * @param period     the time period for the booking
     * @return the ID of the newly created booking
     * @throws RoomNotFoundException      if the room does not exist
     * @throws RoomNotAvailableException if the room is not available for the requested period
     */
    public BookingId bookRoom(RoomId roomId, EmployeeId employeeId, BookingPeriod period) {
        Objects.requireNonNull(roomId, "Room ID must not be null");
        Objects.requireNonNull(employeeId, "Employee ID must not be null");
        Objects.requireNonNull(period, "Booking period must not be null");

        // Load room
        Room room = roomRepository.findById(roomId)
            .orElseThrow(() -> new RoomNotFoundException(roomId));

        // Load existing bookings for this room
        Set<Booking> existingBookings = bookingRepository.findByRoomId(roomId);

        // Validate room availability (throws exception if not available)
        room.validateAvailability(existingBookings, period);

        // Create new booking in the use case layer
        Booking newBooking = Booking.create(roomId, employeeId, period);

        // Save new booking
        bookingRepository.save(newBooking);

        return newBooking.id();
    }
}
