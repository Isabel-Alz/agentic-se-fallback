package com.innoq.calvin.infrastructure.persistence;

import com.innoq.calvin.application.booking.BookingRepository;
import com.innoq.calvin.domain.booking.Booking;
import com.innoq.calvin.domain.booking.BookingId;
import com.innoq.calvin.domain.booking.RoomId;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

/**
 * Spring Data JDBC repository interface.
 * Internal infrastructure interface - do not use directly outside this package.
 */
interface SpringDataJdbcBookingCrudRepository extends CrudRepository<Booking, BookingId> {
    Set<Booking> findByRoomId(RoomId roomId);
}

/**
 * Adapter that implements the BookingRepository port using Spring Data JDBC.
 * This provides the bridge between the application layer's port and Spring Data JDBC.
 */
@Component
class SpringDataJdbcBookingRepositoryAdapter implements BookingRepository {

    private final SpringDataJdbcBookingCrudRepository crudRepository;

    SpringDataJdbcBookingRepositoryAdapter(SpringDataJdbcBookingCrudRepository crudRepository) {
        this.crudRepository = crudRepository;
    }

    @Override
    public Booking save(Booking booking) {
        return crudRepository.save(booking);
    }

    @Override
    public java.util.Optional<Booking> findById(BookingId id) {
        return crudRepository.findById(id);
    }

    @Override
    public Set<Booking> findByRoomId(RoomId roomId) {
        return crudRepository.findByRoomId(roomId);
    }

    @Override
    public Set<Booking> findAll() {
        Set<Booking> bookings = new HashSet<>();
        crudRepository.findAll().forEach(bookings::add);
        return bookings;
    }
}
