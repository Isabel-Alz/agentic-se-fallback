package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.Booking;
import com.innoq.calvin.domain.booking.BookingPeriod;
import com.innoq.calvin.domain.booking.Room;
import com.innoq.calvin.domain.booking.RoomId;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Set;

/**
 * Use case for checking room availability for a given time period.
 */
@Service
public class CheckRoomAvailabilityUseCase {

    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public CheckRoomAvailabilityUseCase(
        RoomRepository roomRepository,
        BookingRepository bookingRepository
    ) {
        this.roomRepository = Objects.requireNonNull(roomRepository, "RoomRepository must not be null");
        this.bookingRepository = Objects.requireNonNull(bookingRepository, "BookingRepository must not be null");
    }

    /**
     * Checks if a room is available for the requested period.
     *
     * @param roomId the ID of the room to check
     * @param period the time period to check availability for
     * @return true if the room is available, false otherwise
     * @throws RoomNotFoundException if the room does not exist
     */
    public boolean checkAvailability(RoomId roomId, BookingPeriod period) {
        Objects.requireNonNull(roomId, "Room ID must not be null");
        Objects.requireNonNull(period, "Booking period must not be null");

        Room room = roomRepository.findById(roomId)
            .orElseThrow(() -> new RoomNotFoundException(roomId));

        Set<Booking> existingBookings = bookingRepository.findByRoomId(roomId);
        return room.isAvailable(existingBookings, period);
    }
}
