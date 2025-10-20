package com.innoq.calvin.infrastructure.persistence.converters;

import com.innoq.calvin.domain.booking.RoomId;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

@ReadingConverter
public class RoomIdReadingConverter implements Converter<String, RoomId> {
    @Override
    public RoomId convert(String source) {
        return new RoomId(source);
    }
}
