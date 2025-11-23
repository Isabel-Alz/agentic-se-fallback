package com.innoq.calvin.infrastructure.web.booking;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.innoq.calvin.application.booking.BookRoomUseCase;
import com.innoq.calvin.application.booking.CheckRoomAvailabilityUseCase;
import com.innoq.calvin.application.booking.RoomNotFoundException;
import com.innoq.calvin.domain.booking.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {RoomController.class},
    excludeAutoConfiguration = {org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class})
class RoomControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private BookRoomUseCase bookRoomUseCase;

    @MockBean
    private CheckRoomAvailabilityUseCase checkRoomAvailabilityUseCase;

    @Test
    void shouldBookRoomSuccessfully() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        BookingId bookingId = BookingId.generate();
        BookRoomRequest request = new BookRoomRequest(
            "emp-torben",
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0),
            "Sprint Planning"
        );

        when(bookRoomUseCase.bookRoom(any(RoomId.class), any(EmployeeId.class), any(BookingPeriod.class), any(String.class)))
            .thenReturn(bookingId);

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.bookingId").value(bookingId.value().toString()))
            .andExpect(jsonPath("$.roomId").value(roomId))
            .andExpect(jsonPath("$.employeeId").value("emp-torben"))
            .andExpect(jsonPath("$.startTime").value("2025-10-17T10:00:00"))
            .andExpect(jsonPath("$.endTime").value("2025-10-17T12:00:00"))
            .andExpect(jsonPath("$.meetingTitle").value("Sprint Planning"))
            .andExpect(jsonPath("$.status").value("CONFIRMED"));

        verify(bookRoomUseCase).bookRoom(
            eq(new RoomId(roomId)),
            eq(new EmployeeId("emp-torben")),
            eq(new BookingPeriod(
                LocalDateTime.of(2025, 10, 17, 10, 0),
                LocalDateTime.of(2025, 10, 17, 12, 0)
            )),
            eq("Sprint Planning")
        );
    }

    @Test
    void shouldReturn404WhenRoomNotFound() throws Exception {
        // Given
        String roomId = "non-existent-room";
        BookRoomRequest request = new BookRoomRequest(
            "emp-torben",
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0),
            "Team Meeting"
        );

        when(bookRoomUseCase.bookRoom(any(RoomId.class), any(EmployeeId.class), any(BookingPeriod.class), any(String.class)))
            .thenThrow(new RoomNotFoundException(new RoomId(roomId)));

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("Not Found"))
            .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void shouldReturn409WhenRoomNotAvailable() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        BookRoomRequest request = new BookRoomRequest(
            "emp-torben",
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0),
            "Daily Standup"
        );

        when(bookRoomUseCase.bookRoom(any(RoomId.class), any(EmployeeId.class), any(BookingPeriod.class), any(String.class)))
            .thenThrow(new RoomNotAvailableException(
                new RoomId(roomId),
                new BookingPeriod(
                    LocalDateTime.of(2025, 10, 17, 10, 0),
                    LocalDateTime.of(2025, 10, 17, 12, 0)
                )
            ));

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isConflict())
            .andExpect(jsonPath("$.error").value("Conflict"))
            .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void shouldReturn400WhenEndTimeBeforeStartTime() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        BookRoomRequest request = new BookRoomRequest(
            "emp-torben",
            LocalDateTime.of(2025, 10, 17, 12, 0),
            LocalDateTime.of(2025, 10, 17, 10, 0),
            "Code Review"
        );

        when(bookRoomUseCase.bookRoom(any(RoomId.class), any(EmployeeId.class), any(BookingPeriod.class), any(String.class)))
            .thenThrow(new IllegalArgumentException("End time must be after start time"));

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void shouldReturn400WhenEmployeeIdMissing() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        String requestJson = """
            {
                "startTime": "2025-10-17T10:00:00",
                "endTime": "2025-10-17T12:00:00",
                "meetingTitle": "Team Sync"
            }
            """;

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("Validation failed"))
            .andExpect(jsonPath("$.fieldErrors.employeeId").value("Employee ID is required"));
    }

    @Test
    void shouldReturn400WhenEmployeeIdIsBlank() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        BookRoomRequest request = new BookRoomRequest(
            "",
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0),
            "Client Meeting"
        );

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("Validation failed"))
            .andExpect(jsonPath("$.fieldErrors.employeeId").value("Employee ID is required"));
    }

    @Test
    void shouldReturn400WhenStartTimeMissing() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        String requestJson = """
            {
                "employeeId": "emp-torben",
                "endTime": "2025-10-17T12:00:00",
                "meetingTitle": "Workshop"
            }
            """;

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("Validation failed"))
            .andExpect(jsonPath("$.fieldErrors.startTime").value("Start time is required"));
    }

    @Test
    void shouldReturn400WhenEndTimeMissing() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        String requestJson = """
            {
                "employeeId": "emp-torben",
                "startTime": "2025-10-17T10:00:00",
                "meetingTitle": "Workshop"
            }
            """;

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("Validation failed"))
            .andExpect(jsonPath("$.fieldErrors.endTime").value("End time is required"));
    }

    @Test
    void shouldReturn400WhenMeetingTitleMissing() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        String requestJson = """
            {
                "employeeId": "emp-torben",
                "startTime": "2025-10-17T10:00:00",
                "endTime": "2025-10-17T12:00:00"
            }
            """;

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("Validation failed"))
            .andExpect(jsonPath("$.fieldErrors.meetingTitle").value("Meeting title is required"));
    }

    @Test
    void shouldReturn400WhenMeetingTitleIsBlank() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        BookRoomRequest request = new BookRoomRequest(
            "emp-torben",
            LocalDateTime.of(2025, 10, 17, 10, 0),
            LocalDateTime.of(2025, 10, 17, 12, 0),
            ""
        );

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("Validation failed"))
            .andExpect(jsonPath("$.fieldErrors.meetingTitle").value("Meeting title is required"));
    }

    @Test
    void shouldReturn400WhenMultipleFieldsAreMissing() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        String requestJson = "{}";

        // When & Then
        mockMvc.perform(post("/api/rooms/{roomId}/book", roomId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").value("Validation failed"))
            .andExpect(jsonPath("$.fieldErrors.employeeId").exists())
            .andExpect(jsonPath("$.fieldErrors.startTime").exists())
            .andExpect(jsonPath("$.fieldErrors.endTime").exists())
            .andExpect(jsonPath("$.fieldErrors.meetingTitle").exists());
    }

    @Test
    void shouldReturnAvailableWhenRoomIsAvailable() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        LocalDateTime startTime = LocalDateTime.of(2025, 10, 17, 10, 0);
        LocalDateTime endTime = LocalDateTime.of(2025, 10, 17, 12, 0);

        when(checkRoomAvailabilityUseCase.checkAvailability(any(RoomId.class), any(BookingPeriod.class)))
            .thenReturn(true);

        // When & Then
        mockMvc.perform(get("/api/rooms/{roomId}/availability", roomId)
                .param("startTime", startTime.toString())
                .param("endTime", endTime.toString()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.roomId").value(roomId))
            .andExpect(jsonPath("$.period.startTime").value("2025-10-17T10:00:00"))
            .andExpect(jsonPath("$.period.endTime").value("2025-10-17T12:00:00"))
            .andExpect(jsonPath("$.availabilityStatus").value("AVAILABLE"));

        verify(checkRoomAvailabilityUseCase).checkAvailability(
            eq(new RoomId(roomId)),
            eq(new BookingPeriod(startTime, endTime))
        );
    }

    @Test
    void shouldReturnUnavailableWhenRoomIsNotAvailable() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        LocalDateTime startTime = LocalDateTime.of(2025, 10, 17, 10, 0);
        LocalDateTime endTime = LocalDateTime.of(2025, 10, 17, 12, 0);

        when(checkRoomAvailabilityUseCase.checkAvailability(any(RoomId.class), any(BookingPeriod.class)))
            .thenReturn(false);

        // When & Then
        mockMvc.perform(get("/api/rooms/{roomId}/availability", roomId)
                .param("startTime", startTime.toString())
                .param("endTime", endTime.toString()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.roomId").value(roomId))
            .andExpect(jsonPath("$.period.startTime").value("2025-10-17T10:00:00"))
            .andExpect(jsonPath("$.period.endTime").value("2025-10-17T12:00:00"))
            .andExpect(jsonPath("$.availabilityStatus").value("UNAVAILABLE"));
    }

    @Test
    void shouldReturn404WhenCheckingAvailabilityForNonExistentRoom() throws Exception {
        // Given
        String roomId = "non-existent-room";
        LocalDateTime startTime = LocalDateTime.of(2025, 10, 17, 10, 0);
        LocalDateTime endTime = LocalDateTime.of(2025, 10, 17, 12, 0);

        when(checkRoomAvailabilityUseCase.checkAvailability(any(RoomId.class), any(BookingPeriod.class)))
            .thenThrow(new RoomNotFoundException(new RoomId(roomId)));

        // When & Then
        mockMvc.perform(get("/api/rooms/{roomId}/availability", roomId)
                .param("startTime", startTime.toString())
                .param("endTime", endTime.toString()))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("Not Found"))
            .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void shouldReturn400WhenCheckingAvailabilityWithInvalidPeriod() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        LocalDateTime startTime = LocalDateTime.of(2025, 10, 17, 12, 0);
        LocalDateTime endTime = LocalDateTime.of(2025, 10, 17, 10, 0);

        when(checkRoomAvailabilityUseCase.checkAvailability(any(RoomId.class), any(BookingPeriod.class)))
            .thenThrow(new IllegalArgumentException("End time must be after start time"));

        // When & Then
        mockMvc.perform(get("/api/rooms/{roomId}/availability", roomId)
                .param("startTime", startTime.toString())
                .param("endTime", endTime.toString()))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Bad Request"))
            .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void shouldReturn400WhenStartTimeIsNull() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        LocalDateTime endTime = LocalDateTime.of(2025, 10, 17, 12, 0);

        // When & Then
        mockMvc.perform(get("/api/rooms/{roomId}/availability", roomId)
                .param("endTime", endTime.toString()))
            .andExpect(status().isBadRequest());

        verify(checkRoomAvailabilityUseCase, never()).checkAvailability(any(), any());
    }

    @Test
    void shouldReturn400WhenEndTimeIsNull() throws Exception {
        // Given
        String roomId = "meeting-room-1";
        LocalDateTime startTime = LocalDateTime.of(2025, 10, 17, 10, 0);

        // When & Then
        mockMvc.perform(get("/api/rooms/{roomId}/availability", roomId)
                .param("startTime", startTime.toString()))
            .andExpect(status().isBadRequest());

        verify(checkRoomAvailabilityUseCase, never()).checkAvailability(any(), any());
    }

    @Test
    void shouldReturn400WhenBothTimeParametersAreNull() throws Exception {
        // Given
        String roomId = "meeting-room-1";

        // When & Then
        mockMvc.perform(get("/api/rooms/{roomId}/availability", roomId))
            .andExpect(status().isBadRequest());

        verify(checkRoomAvailabilityUseCase, never()).checkAvailability(any(), any());
    }
}
