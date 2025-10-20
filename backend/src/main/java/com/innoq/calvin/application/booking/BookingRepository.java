package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.Booking;
import com.innoq.calvin.domain.booking.BookingId;
import com.innoq.calvin.domain.booking.RoomId;
import org.jmolecules.ddd.annotation.Repository;

import java.util.Optional;
import java.util.Set;

/**
 * Repository interface for managing Booking aggregates.
 */
@Repository
public interface BookingRepository {

    /**
     * Saves a booking.
     *
     * @param booking the booking to save
     * @return the saved booking
     */
    Booking save(Booking booking);

    /**
     * Finds a booking by its ID.
     *
     * @param id the booking ID
     * @return an Optional containing the booking if found, empty otherwise
     */
    Optional<Booking> findById(BookingId id);

    /**
     * Finds all bookings for a specific room.
     *
     * @param roomId the room ID
     * @return a set of bookings for the room
     */
    Set<Booking> findByRoomId(RoomId roomId);

    /**
     * Finds all bookings.
     *
     * @return a set of all bookings
     */
    Set<Booking> findAll();
}
