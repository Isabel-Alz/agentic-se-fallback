package com.innoq.calvin.infrastructure.web.booking;

import com.innoq.calvin.application.booking.ListBookingsUseCase;
import com.innoq.calvin.domain.booking.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {BookingController.class},
    excludeAutoConfiguration = {org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class})
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ListBookingsUseCase listBookingsUseCase;

    @Test
    void shouldListAllBookings() throws Exception {
        // Given
        Booking booking1 = Booking.create(
            new RoomId("meeting-room-1"),
            new EmployeeId("emp-torben"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            ),
            "Sprint Planning"
        );

        Booking booking2 = Booking.create(
            new RoomId("meeting-room-2"),
            new EmployeeId("emp-max"),
            new BookingPeriod(
                LocalDateTime.of(2025, 10, 18, 14, 0),
                LocalDateTime.of(2025, 10, 18, 16, 0)
            ),
            "Client Meeting"
        );

        when(listBookingsUseCase.listAllBookings()).thenReturn(List.of(booking1, booking2));

        // When & Then
        mockMvc.perform(get("/api/bookings"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$[0].bookingId").value(booking1.id().value().toString()))
            .andExpect(jsonPath("$[0].roomId").value("meeting-room-1"))
            .andExpect(jsonPath("$[0].employeeId").value("emp-torben"))
            .andExpect(jsonPath("$[0].startTime").value("2025-10-17T10:00:00"))
            .andExpect(jsonPath("$[0].endTime").value("2025-10-17T12:00:00"))
            .andExpect(jsonPath("$[0].meetingTitle").value("Sprint Planning"))
            .andExpect(jsonPath("$[1].bookingId").value(booking2.id().value().toString()))
            .andExpect(jsonPath("$[1].roomId").value("meeting-room-2"))
            .andExpect(jsonPath("$[1].employeeId").value("emp-max"))
            .andExpect(jsonPath("$[1].startTime").value("2025-10-18T14:00:00"))
            .andExpect(jsonPath("$[1].endTime").value("2025-10-18T16:00:00"))
            .andExpect(jsonPath("$[1].meetingTitle").value("Client Meeting"));

        verify(listBookingsUseCase).listAllBookings();
    }

    @Test
    void shouldReturnEmptyListWhenNoBookings() throws Exception {
        // Given
        when(listBookingsUseCase.listAllBookings()).thenReturn(List.of());

        // When & Then
        mockMvc.perform(get("/api/bookings"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        verify(listBookingsUseCase).listAllBookings();
    }
}
