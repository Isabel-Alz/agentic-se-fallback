package com.innoq.calvin.domain.booking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeIdTest {

    @Test
    void shouldCreateValidEmployeeId() {
        // Given
        String value = "emp-torben";

        // When
        EmployeeId employeeId = new EmployeeId(value);

        // Then
        assertEquals(value, employeeId.value());
    }

    @Test
    void shouldRejectNullValue() {
        // When & Then
        assertThrows(NullPointerException.class, () -> new EmployeeId(null));
    }

    @Test
    void shouldRejectEmptyValue() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> new EmployeeId(""));
    }

    @Test
    void shouldRejectBlankValue() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> new EmployeeId("   "));
    }

    @Test
    void shouldTrimValue() {
        // Given
        String value = "  emp-torben  ";

        // When
        EmployeeId employeeId = new EmployeeId(value);

        // Then
        assertEquals("emp-torben", employeeId.value());
    }
}
