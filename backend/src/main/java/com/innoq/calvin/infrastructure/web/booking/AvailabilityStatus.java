package com.innoq.calvin.infrastructure.web.booking;

/**
 * Represents the availability status of a room for a given time period.
 */
public enum AvailabilityStatus {
    /**
     * The room is available for the entire requested period.
     */
    AVAILABLE,

    /**
     * The room is not available (has overlapping bookings).
     */
    UNAVAILABLE
}
