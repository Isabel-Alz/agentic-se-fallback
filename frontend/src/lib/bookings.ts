/**
 * Placeholder booking API for early integration.
 * This module simulates creating a booking and can be replaced with a real API later.
 */

import type { BookingTimeSlot } from '@/types/booking';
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

/**
 * Simulate network latency
 */
function delay(ms: number): Promise<void> {
  return new Promise((resolve) => setTimeout(resolve, ms));
}

export type RoomAvailability = 'available' | 'partially' | 'unavailable';

/**
 * Simulated API fetch for room availability.
 * Uses checksum-based logic instead of text-based matching.
 */
export async function fetchRoomAvailability(room: Room, date: Date, ctx: ApiContext, timeSlot?: BookingTimeSlot): Promise<RoomAvailability> {
  // Log simulated API call
  const dateStr = date.toISOString().split('T')[0];
  const slotStr = timeSlot ? `${timeSlot.start}-${timeSlot.end}` : 'all-day';
  console.log(`GET bookings-service/availabilities/${room.id}?date=${dateStr}&slot=${slotStr} User:${ctx.username}`);

  // Simulate network delay
  await delay(200 + Math.random() * 300);

  // Mock logic based on room ID checksum and day of week
  const dayOfWeek = date.getDay();
  const checksum = room.id.split('').reduce((sum, char) => sum + char.charCodeAt(0), 0);

  const score = checksum + dayOfWeek;

  if (score % 3 === 0) return 'unavailable';
  if (score % 2 === 0) return 'partially';

  return 'available';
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
