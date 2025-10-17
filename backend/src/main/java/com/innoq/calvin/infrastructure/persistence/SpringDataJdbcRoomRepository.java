package com.innoq.calvin.infrastructure.persistence;

import com.innoq.calvin.application.booking.RoomRepository;
import com.innoq.calvin.domain.booking.Room;
import com.innoq.calvin.domain.booking.RoomId;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JDBC implementation of the RoomRepository.
 * This adapter implements the RoomRepository port from the application layer.
 */
@Repository
public interface SpringDataJdbcRoomRepository extends CrudRepository<Room, RoomId>, RoomRepository {
    // All methods are inherited from CrudRepository and RoomRepository
}
