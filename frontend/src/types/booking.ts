// Booking types for Calvin prototype
// Based on AR006 user story requirements

export interface BookingTimeSlot {
  start: string; // Format: "HH:mm"
  end: string;   // Format: "HH:mm"
}

export interface BookingRequest {
  locationId: string;
  date: Date;
  timeSlot: BookingTimeSlot;
  isFullDay: boolean;
  resourceType: 'room' | 'workspace';
  resourceId?: string;
}

export interface BookingFormData {
  date?: Date;
  timeSlot?: BookingTimeSlot;
  isFullDay: boolean;
  quickTimeRange?: 'morning' | 'afternoon' | 'fullday';
}

export type BookingStep = 'date' | 'time' | 'resource' | 'confirmation';

export interface BookingState {
  currentStep: BookingStep;
  formData: BookingFormData;
  selectedLocation: string;
  isLoading: boolean;
  error: string | null;
}

/**
 * Employee booking from backend API
 * Represents a booking for a specific employee
 */
export interface EmployeeBooking {
  bookingId: string;
  roomId: string;
  employeeId: string;
  startTime: string; // ISO-8601 DateTime string
  endTime: string;   // ISO-8601 DateTime string
}