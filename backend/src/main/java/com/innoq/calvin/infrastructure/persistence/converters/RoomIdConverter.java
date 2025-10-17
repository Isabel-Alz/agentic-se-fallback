package com.innoq.calvin.infrastructure.persistence.converters;

import com.innoq.calvin.domain.booking.RoomId;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.data.convert.WritingConverter;

@ReadingConverter
class RoomIdReadingConverter implements Converter<String, RoomId> {
    @Override
    public RoomId convert(String source) {
        return new RoomId(source);
    }
}

@WritingConverter
class RoomIdWritingConverter implements Converter<RoomId, String> {
    @Override
    public String convert(RoomId source) {
        return source.value();
    }
}
