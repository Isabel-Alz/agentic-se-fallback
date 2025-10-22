package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.BookingPeriod;
import com.innoq.calvin.domain.booking.Room;
import com.innoq.calvin.domain.booking.RoomId;
import org.springframework.stereotype.Service;

/**
 * Use case for checking room availability for a given time period.
 */
@Service
public class CheckRoomAvailabilityUseCase {

    private final RoomRepository roomRepository;

    public CheckRoomAvailabilityUseCase(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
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
        Room room = roomRepository.findById(roomId)
            .orElseThrow(() -> new RoomNotFoundException(roomId));

        return room.isAvailable(period);
    }
}
