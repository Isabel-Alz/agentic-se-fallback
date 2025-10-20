package com.innoq.calvin.infrastructure.persistence.converters;

import com.innoq.calvin.domain.booking.BookingId;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

import java.util.UUID;

@ReadingConverter
public class BookingIdReadingConverter implements Converter<UUID, BookingId> {
    @Override
    public BookingId convert(UUID source) {
        return new BookingId(source);
    }
}
