package com.innoq.calvin.infrastructure.persistence.converters;

import com.innoq.calvin.domain.booking.BookingPeriod;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.data.convert.WritingConverter;

import java.time.LocalDateTime;

/**
 * Note: BookingPeriod is stored as two separate columns (start_time, end_time) in the database.
 * Spring Data JDBC will handle the mapping automatically through the Booking record fields.
 * These converters are placeholders for custom conversion logic if needed in the future.
 */
@ReadingConverter
class BookingPeriodReadingConverter implements Converter<String, BookingPeriod> {
    @Override
    public BookingPeriod convert(String source) {
        // This converter is not actually used since BookingPeriod fields are mapped directly
        // Kept for potential future use if serialization to JSON/String is needed
        throw new UnsupportedOperationException("BookingPeriod is mapped through component fields");
    }
}

@WritingConverter
class BookingPeriodWritingConverter implements Converter<BookingPeriod, String> {
    @Override
    public String convert(BookingPeriod source) {
        // This converter is not actually used since BookingPeriod fields are mapped directly
        // Kept for potential future use if serialization to JSON/String is needed
        throw new UnsupportedOperationException("BookingPeriod is mapped through component fields");
    }
}
