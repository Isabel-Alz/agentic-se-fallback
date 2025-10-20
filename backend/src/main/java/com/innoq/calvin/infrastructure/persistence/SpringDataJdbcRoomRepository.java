package com.innoq.calvin.infrastructure.persistence;

import com.innoq.calvin.application.booking.RoomRepository;
import com.innoq.calvin.domain.booking.Room;
import com.innoq.calvin.domain.booking.RoomId;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

/**
 * Spring Data JDBC repository interface.
 * Internal infrastructure interface - do not use directly outside this package.
 */
interface SpringDataJdbcRoomCrudRepository extends CrudRepository<Room, RoomId> {
}

/**
 * Adapter that implements the RoomRepository port using Spring Data JDBC.
 * This provides the bridge between the application layer's port and Spring Data JDBC.
 */
@Component
class SpringDataJdbcRoomRepositoryAdapter implements RoomRepository {

    private final SpringDataJdbcRoomCrudRepository crudRepository;

    SpringDataJdbcRoomRepositoryAdapter(SpringDataJdbcRoomCrudRepository crudRepository) {
        this.crudRepository = crudRepository;
    }

    @Override
    public java.util.Optional<Room> findById(RoomId id) {
        return crudRepository.findById(id);
    }

    @Override
    public Room save(Room room) {
        return crudRepository.save(room);
    }
}
