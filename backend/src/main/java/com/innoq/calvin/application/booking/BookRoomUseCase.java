package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.UUID;

/**
 * Use case for booking a room.
 * Orchestrates the booking process by loading the room, validating availability,
 * and persisting the booking.
 */
@Service
@Transactional
public class BookRoomUseCase {

    private final RoomRepository roomRepository;

    public BookRoomUseCase(RoomRepository roomRepository) {
        this.roomRepository = Objects.requireNonNull(roomRepository, "RoomRepository must not be null");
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
    public UUID bookRoom(RoomId roomId, EmployeeId employeeId, BookingPeriod period) {
        Objects.requireNonNull(roomId, "Room ID must not be null");
        Objects.requireNonNull(employeeId, "Employee ID must not be null");
        Objects.requireNonNull(period, "Booking period must not be null");

        // Load room
        Room room = roomRepository.findById(roomId)
            .orElseThrow(() -> new RoomNotFoundException(roomId));

        // Book room (validates availability internally)
        UUID bookingId = room.bookRoom(employeeId, period);

        // Save room with new booking
        roomRepository.save(room);

        return bookingId;
    }
}
