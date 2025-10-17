package com.innoq.calvin.infrastructure.persistence;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.AbstractJdbcConfiguration;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;

import java.util.Collections;
import java.util.List;

@Configuration
@EnableJdbcRepositories(basePackages = "com.innoq.calvin.infrastructure.persistence")
public class JdbcConfig extends AbstractJdbcConfiguration {

    @Override
    protected List<Object> userConverters() {
        // Converters are loaded automatically via @ReadingConverter and @WritingConverter
        return Collections.emptyList();
    }
}
