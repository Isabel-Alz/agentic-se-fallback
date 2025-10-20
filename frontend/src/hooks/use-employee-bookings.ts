import { useState, useEffect } from 'react';
import { fetchEmployeeBookings } from '@/lib/bookings';
import type { EmployeeBooking } from '@/types/booking';
import { useCurrentUser } from './use-current-user';

interface UseEmployeeBookingsResult {
  bookings: EmployeeBooking[];
  isLoading: boolean;
  error: string | null;
  refetch: () => void;
}

/**
 * Hook to fetch and manage employee bookings.
 * Automatically fetches bookings on mount and provides refetch functionality.
 */
export function useEmployeeBookings(): UseEmployeeBookingsResult {
  const currentUser = useCurrentUser();
  const [bookings, setBookings] = useState<EmployeeBooking[]>([]);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const fetchBookings = async () => {
    setIsLoading(true);
    setError(null);

    try {
      const data = await fetchEmployeeBookings({ username: currentUser.username });
      setBookings(data);
    } catch (err) {
      const errorMessage = err instanceof Error ? err.message : 'Fehler beim Laden der Buchungen';
      setError(errorMessage);
      console.error('Error fetching employee bookings:', err);
    } finally {
      setIsLoading(false);
    }
  };

  useEffect(() => {
    fetchBookings();
  }, [currentUser.username]);

  return {
    bookings,
    isLoading,
    error,
    refetch: fetchBookings,
  };
}
