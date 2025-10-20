package com.innoq.calvin.domain.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class BookingPeriodTest {

    @Test
    void shouldCreateValidBookingPeriod() {
        // Given
        LocalDateTime start = LocalDateTime.of(2025, 10, 17, 10, 0);
        LocalDateTime end = LocalDateTime.of(2025, 10, 17, 12, 0);

        // When
        BookingPeriod period = new BookingPeriod(start, end);

        // Then
        assertEquals(start, period.startTime());
        assertEquals(end, period.endTime());
    }

    @Test
    void shouldRejectWhenEndIsBeforeStart() {
        // Given
        LocalDateTime start = LocalDateTime.of(2025, 10, 17, 12, 0);
        LocalDateTime end = LocalDateTime.of(2025, 10, 17, 10, 0);

        // When & Then
        assertThrows(IllegalArgumentException.class, () -> new BookingPeriod(start, end));
    }

    @Test
    void shouldRejectWhenStartEqualsEnd() {
        // Given
        LocalDateTime time = LocalDateTime.of(2025, 10, 17, 10, 0);

        // When & Then
        assertThrows(IllegalArgumentException.class, () -> new BookingPeriod(time, time));
    }

    @Test
    void shouldRejectNullStart() {
        // Given
        LocalDateTime end = LocalDateTime.of(2025, 10, 17, 12, 0);

        // When & Then
        assertThrows(NullPointerException.class, () -> new BookingPeriod(null, end));
    }

    @Test
    void shouldRejectNullEnd() {
        // Given
        LocalDateTime start = LocalDateTime.of(2025, 10, 17, 10, 0);

        // When & Then
        assertThrows(NullPointerException.class, () -> new BookingPeriod(start, null));
    }

    @Test
    void shouldDetectOverlappingPeriods() {
        // Given
        BookingPeriod period1 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );
        BookingPeriod period2 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 11, 0),
            LocalDateTime.of(2025, 10, 17, 13, 0)
        );

        // When & Then
        assertTrue(period1.overlapsWith(period2));
        assertTrue(period2.overlapsWith(period1));
    }

    @Test
    void shouldDetectNonOverlappingPeriods() {
        // Given
        BookingPeriod period1 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );
        BookingPeriod period2 = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 12, 0),
            LocalDateTime.of(2025, 10, 17, 14, 0)
        );

        // When & Then
        assertFalse(period1.overlapsWith(period2));
        assertFalse(period2.overlapsWith(period1));
    }

    @Test
    void shouldDetectOverlapWhenOnePeriodContainsAnother() {
        // Given
        BookingPeriod outer = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 9, 0),
            LocalDateTime.of(2025, 10, 17, 14, 0)
        );
        BookingPeriod inner = new BookingPeriod(
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0)
        );

        // When & Then
        assertTrue(outer.overlapsWith(inner));
        assertTrue(inner.overlapsWith(outer));
    }
}
