package com.innoq.calvin.infrastructure.persistence.converters;

import com.innoq.calvin.domain.booking.BookingId;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.UUID;

@WritingConverter
public class BookingIdWritingConverter implements Converter<BookingId, UUID> {
    @Override
    public UUID convert(BookingId source) {
        return source.value();
    }
}
