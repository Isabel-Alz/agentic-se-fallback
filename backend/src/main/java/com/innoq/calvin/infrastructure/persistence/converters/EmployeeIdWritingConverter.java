package com.innoq.calvin.infrastructure.persistence.converters;

import com.innoq.calvin.domain.booking.EmployeeId;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

@WritingConverter
public class EmployeeIdWritingConverter implements Converter<EmployeeId, String> {
    @Override
    public String convert(EmployeeId source) {
        return source.value();
    }
}
