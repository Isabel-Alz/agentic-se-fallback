package com.innoq.calvin.application.booking;

import com.innoq.calvin.domain.booking.Room;
import com.innoq.calvin.domain.booking.RoomId;
import org.jmolecules.ddd.annotation.Repository;

import java.util.Optional;

@Repository
public interface RoomRepository {

    /**
     * Finds a room by its ID.
     *
     * @param id the room ID
     * @return an Optional containing the room if found, empty otherwise
     */
    Optional<Room> findById(RoomId id);

    /**
     * Saves a room.
     *
     * @param room the room to save
     * @return the saved room
     */
    Room save(Room room);
}
