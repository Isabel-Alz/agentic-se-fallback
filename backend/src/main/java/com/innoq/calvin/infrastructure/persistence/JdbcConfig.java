package com.innoq.calvin.infrastructure.persistence;

import com.innoq.calvin.infrastructure.persistence.converters.BookingIdReadingConverter;
import com.innoq.calvin.infrastructure.persistence.converters.BookingIdWritingConverter;
import com.innoq.calvin.infrastructure.persistence.converters.EmployeeIdReadingConverter;
import com.innoq.calvin.infrastructure.persistence.converters.EmployeeIdWritingConverter;
import com.innoq.calvin.infrastructure.persistence.converters.RoomIdReadingConverter;
import com.innoq.calvin.infrastructure.persistence.converters.RoomIdWritingConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.AbstractJdbcConfiguration;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableJdbcRepositories(basePackages = "com.innoq.calvin.infrastructure.persistence")
public class JdbcConfig extends AbstractJdbcConfiguration {

    @Override
    protected List<Object> userConverters() {
        return Arrays.asList(
            new BookingIdReadingConverter(),
            new BookingIdWritingConverter(),
            new RoomIdReadingConverter(),
            new RoomIdWritingConverter(),
            new EmployeeIdReadingConverter(),
            new EmployeeIdWritingConverter()
        );
    }
}
