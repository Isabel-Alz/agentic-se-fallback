package com.innoq.calvin.infrastructure.persistence.converters;

import com.innoq.calvin.domain.booking.EmployeeId;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

@ReadingConverter
public class EmployeeIdReadingConverter implements Converter<String, EmployeeId> {
    @Override
    public EmployeeId convert(String source) {
        return new EmployeeId(source);
    }
}
