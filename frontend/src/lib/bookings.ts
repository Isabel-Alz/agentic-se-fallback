/**
 * Booking API for Calvin prototype.
 * This module handles booking operations including creation and retrieval.
 */

import type { BookingTimeSlot, EmployeeBooking } from '@/types/booking';
import type { Room } from '@/types/location';

export interface ApiContext {
  username: string;
}

export type ResourceType = 'room' | 'workspace';

export interface CreateBookingInput {
  locationId: string;
  date: Date;
  resourceType: ResourceType;
  resourceId: string;
  timeSlot: BookingTimeSlot;
}

export interface CreateBookingResponse {
  bookingId: string;
  roomId: string;
  employeeId: string;
  startTime: string;
  endTime: string;
  status: 'CONFIRMED' | 'PENDING' | 'FAILED';
}

export interface ApiErrorResponse {
  error: string;
  message: string;
  timestamp: string;
}

export type RoomAvailability = 'available' | 'unavailable';

/**
 * Backend response for room availability check.
 */
interface RoomAvailabilityResponse {
  roomId: string;
  period: {
    startTime: string;
    endTime: string;
  };
  availabilityStatus: 'AVAILABLE' | 'UNAVAILABLE';
}

/**
 * Fetches room availability from the backend API.
 * Checks if a room is available for a given date and time slot.
 */
export async function fetchRoomAvailability(room: Room, date: Date, ctx: ApiContext, timeSlot?: BookingTimeSlot): Promise<RoomAvailability> {
  // Convert date + timeSlot to ISO-8601 DateTime strings
  const dateStr = date.toISOString().split('T')[0]; // YYYY-MM-DD
  const startTime = timeSlot ? `${dateStr}T${timeSlot.start}:00` : `${dateStr}T00:00:00`;
  const endTime = timeSlot ? `${dateStr}T${timeSlot.end}:00` : `${dateStr}T23:59:59`;

  const apiUrl = `http://localhost:8080/api/rooms/${room.id}/availability?startTime=${encodeURIComponent(startTime)}&endTime=${encodeURIComponent(endTime)}`;

  console.log(`GET ${apiUrl} User:${ctx.username}`);

  try {
    const response = await fetch(apiUrl, {
      method: 'GET',
      headers: {
        'Content-Type': 'application/json',
      },
    });

    // Handle non-2xx responses
    if (!response.ok) {
      console.error(`Failed to fetch room availability: HTTP ${response.status}`);
      // Fail-safe: return unavailable on error
      return 'unavailable';
    }

    // Parse successful response
    const data: RoomAvailabilityResponse = await response.json();
    console.log('Room availability fetched:', data);

    // Map backend status to frontend type
    return data.availabilityStatus === 'AVAILABLE' ? 'available' : 'unavailable';
  } catch (error) {
    // Network error or parsing error
    console.error('Error fetching room availability:', error);
    // Fail-safe: return unavailable on error
    return 'unavailable';
  }
}

/**
 * Creates a booking via the backend API.
 *
 * @param input - The booking input data
 * @param ctx - API context containing the username (used as employeeId)
 * @returns The created booking response
 * @throws Error with API error message on failure
 */
export async function createBooking(input: CreateBookingInput, ctx: ApiContext): Promise<CreateBookingResponse> {
  // Validate required fields
  if (!input.locationId) {
    throw new Error('locationId is required');
  }
  if (!input.date) {
    throw new Error('date is required');
  }
  if (input.resourceType === 'room' && !input.resourceId) {
    throw new Error('resourceId is required when resourceType is "room"');
  }

  // Convert date + timeSlot to ISO-8601 DateTime strings
  const dateStr = input.date.toISOString().split('T')[0]; // YYYY-MM-DD
  const startTime = `${dateStr}T${input.timeSlot.start}:00`; // e.g., "2025-10-17T09:00:00"
  const endTime = `${dateStr}T${input.timeSlot.end}:00`;     // e.g., "2025-10-17T18:00:00"

  // Prepare request body according to API spec
  const requestBody = {
    employeeId: ctx.username, // Use username as employeeId for prototype
    startTime,
    endTime,
  };

  const apiUrl = `http://localhost:8080/api/rooms/${input.resourceId}/bookings`;

  console.log(`POST ${apiUrl}`, requestBody);

  try {
    const response = await fetch(apiUrl, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(requestBody),
    });

    // Handle non-2xx responses
    if (!response.ok) {
      const errorData: ApiErrorResponse = await response.json().catch(() => ({
        error: 'Unknown Error',
        message: 'Ein unerwarteter Fehler ist aufgetreten',
        timestamp: new Date().toISOString(),
      }));

      // Throw error with backend message
      throw new Error(errorData.message || `HTTP ${response.status}: ${response.statusText}`);
    }

    // Parse successful response
    const data: CreateBookingResponse = await response.json();
    console.log('Booking created successfully:', data);

    return data;
  } catch (error) {
    // Re-throw error for upstream handling
    if (error instanceof Error) {
      throw error;
    }
    throw new Error('Ein unerwarteter Fehler ist aufgetreten');
  }
}

/**
 * Fetches all bookings for the current user from the backend API.
 * TODO: Backend will filter by authenticated user from auth token
 *
 * @param ctx - API context containing the username
 * @returns Array of employee bookings
 * @throws Error with API error message on failure
 */
export async function fetchEmployeeBookings(ctx: ApiContext): Promise<EmployeeBooking[]> {
  const apiUrl = `http://localhost:8080/api/bookings`;

  console.log(`GET ${apiUrl} User:${ctx.username}`);

  try {
    const response = await fetch(apiUrl, {
      method: 'GET',
      headers: {
        'Content-Type': 'application/json',
      },
    });

    // Handle non-2xx responses
    if (!response.ok) {
      console.error(`Failed to fetch employee bookings: HTTP ${response.status}`);
      throw new Error(`Fehler beim Laden der Buchungen: HTTP ${response.status}`);
    }

    // Parse successful response
    const data: EmployeeBooking[] = await response.json();
    console.log('Employee bookings fetched:', data);

    return data;
  } catch (error) {
    // Network error or parsing error
    console.error('Error fetching employee bookings:', error);
    if (error instanceof Error) {
      throw error;
    }
    throw new Error('Ein unerwarteter Fehler ist aufgetreten beim Laden der Buchungen');
  }
}
