import { Outlet, Link, useParams, useNavigate } from 'react-router-dom';
import { Button } from '@/components/ui/button';
import { useEmployeeBookings } from '@/hooks/use-employee-bookings';
import { useLocation } from '@/hooks/use-location';
import type { EmployeeBooking } from '@/types/booking';

// Helper function to format date and time
function formatBookingDateTime(startTime: string, endTime: string): { date: string; time: string } {
  const start = new Date(startTime);
  const end = new Date(endTime);

  const dateStr = start.toLocaleDateString('de-DE', {
    day: '2-digit',
    month: '2-digit',
    year: 'numeric'
  });

  const timeStr = `${start.toLocaleTimeString('de-DE', { hour: '2-digit', minute: '2-digit' })}–${end.toLocaleTimeString('de-DE', { hour: '2-digit', minute: '2-digit' })}`;

  return { date: dateStr, time: timeStr };
}

// Helper function to check if booking is in the past
function isBookingPast(endTime: string): boolean {
  return new Date(endTime) < new Date();
}

// Layout: Left side shows bookings list, right side renders nested route (detail)
export function BookingsLayout() {
  const { bookings, isLoading, error } = useEmployeeBookings();
  const { locations } = useLocation();

  // Helper to get room name from roomId
  const getRoomName = (roomId: string): string => {
    for (const location of locations) {
      const room = location.rooms?.find(r => r.id === roomId);
      if (room) {
        return `${room.name} (${location.name})`;
      }
    }
    return roomId; // Fallback to ID if room not found
  };

  // Sort bookings chronologically (upcoming first, then past)
  const sortedBookings = [...bookings].sort((a, b) => {
    const aStart = new Date(a.startTime).getTime();
    const bStart = new Date(b.startTime).getTime();
    return aStart - bStart;
  });

  // Separate past and upcoming bookings
  const upcomingBookings = sortedBookings.filter(b => !isBookingPast(b.endTime));
  const pastBookings = sortedBookings.filter(b => isBookingPast(b.endTime));

  return (
    <div className="h-full w-full flex bg-gray-50 overflow-hidden">
      {/* Left: Bookings list */}
      <div className="flex-1 overflow-auto">
        <div className="p-6">
          <h2 className="text-2xl font-bold text-gray-900 mb-6">Meine Buchungen</h2>

          <div className="bg-white rounded-lg border border-gray-200 p-6 shadow-sm space-y-4">
            {isLoading && (
              <p className="text-gray-500">Lade Buchungen...</p>
            )}

            {error && (
              <div className="bg-red-50 border border-red-200 rounded p-4">
                <p className="text-red-800 text-sm font-medium">Fehler beim Laden der Buchungen</p>
                <p className="text-red-600 text-sm">{error}</p>
              </div>
            )}

            {!isLoading && !error && bookings.length === 0 && (
              <p className="text-gray-500">Sie haben derzeit keine Buchungen</p>
            )}

            {!isLoading && !error && bookings.length > 0 && (
              <div className="space-y-6">
                {/* Upcoming bookings */}
                {upcomingBookings.length > 0 && (
                  <div className="space-y-2">
                    <h3 className="text-sm font-semibold text-gray-700">Aktuelle & Zukünftige Buchungen</h3>
                    <ul className="space-y-2">
                      {upcomingBookings.map((booking: EmployeeBooking) => {
                        const { date, time } = formatBookingDateTime(booking.startTime, booking.endTime);
                        const roomName = getRoomName(booking.roomId);
                        return (
                          <li key={booking.bookingId}>
                            <Link
                              to={booking.bookingId}
                              className="block rounded border border-gray-200 hover:border-gray-300 p-3 transition-colors"
                            >
                              <div className="text-sm font-medium text-gray-900">{roomName}</div>
                              <div className="text-xs text-gray-500">{date} • {time}</div>
                            </Link>
                          </li>
                        );
                      })}
                    </ul>
                  </div>
                )}

                {/* Past bookings */}
                {pastBookings.length > 0 && (
                  <div className="space-y-2">
                    <h3 className="text-sm font-semibold text-gray-700">Vergangene Buchungen</h3>
                    <ul className="space-y-2">
                      {pastBookings.map((booking: EmployeeBooking) => {
                        const { date, time } = formatBookingDateTime(booking.startTime, booking.endTime);
                        const roomName = getRoomName(booking.roomId);
                        return (
                          <li key={booking.bookingId}>
                            <Link
                              to={booking.bookingId}
                              className="block rounded border border-gray-200 hover:border-gray-300 p-3 transition-colors opacity-60"
                            >
                              <div className="text-sm font-medium text-gray-900">{roomName}</div>
                              <div className="text-xs text-gray-500">{date} • {time}</div>
                            </Link>
                          </li>
                        );
                      })}
                    </ul>
                  </div>
                )}
              </div>
            )}
          </div>
        </div>
      </div>

      {/* Right: Nested route renders here */}
      <div className="shrink-0">
        <Outlet />
      </div>
    </div>
  );
}

// Right panel: empty if no booking is selected
export function BookingsIndex() {
  return null;
}

// Right panel: detail view for a selected booking
export function BookingDetailRoute() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { bookings } = useEmployeeBookings();
  const { locations } = useLocation();

  // Find the booking by ID
  const booking = bookings.find(b => b.bookingId === id);

  if (!booking) {
    return (
      <div className="w-96 bg-white border-l border-gray-200 h-full flex flex-col">
        <div className="p-4 border-b border-gray-200 flex items-center justify-between">
          <h3 className="text-lg font-semibold text-gray-900">Buchungsdetails</h3>
          <Button variant="ghost" size="sm" onClick={() => navigate('..')}>
            Zur Übersicht
          </Button>
        </div>
        <div className="p-4">
          <p className="text-sm text-gray-500">Buchung nicht gefunden</p>
        </div>
      </div>
    );
  }

  // Get room details
  let roomName = booking.roomId;
  let locationName = '';
  let roomDetails = null;

  for (const location of locations) {
    const room = location.rooms?.find(r => r.id === booking.roomId);
    if (room) {
      roomName = room.name;
      locationName = location.name;
      roomDetails = room;
      break;
    }
  }

  const { date, time } = formatBookingDateTime(booking.startTime, booking.endTime);
  const isPast = isBookingPast(booking.endTime);

  return (
    <div className="w-96 bg-white border-l border-gray-200 h-full flex flex-col">
      <div className="p-4 border-b border-gray-200 flex items-center justify-between">
        <h3 className="text-lg font-semibold text-gray-900">Buchungsdetails</h3>
        <Button variant="ghost" size="sm" onClick={() => navigate('..')}>
          Zur Übersicht
        </Button>
      </div>

      <div className="p-4 space-y-4">
        {isPast && (
          <div className="bg-gray-100 border border-gray-200 rounded p-3">
            <p className="text-xs text-gray-600">Diese Buchung liegt in der Vergangenheit</p>
          </div>
        )}

        <div className="space-y-3">
          <div>
            <label className="text-xs font-semibold text-gray-500 uppercase tracking-wide">Raum</label>
            <p className="text-sm text-gray-900 mt-1">{roomName}</p>
          </div>

          <div>
            <label className="text-xs font-semibold text-gray-500 uppercase tracking-wide">Standort</label>
            <p className="text-sm text-gray-900 mt-1">{locationName}</p>
          </div>

          <div>
            <label className="text-xs font-semibold text-gray-500 uppercase tracking-wide">Datum</label>
            <p className="text-sm text-gray-900 mt-1">{date}</p>
          </div>

          <div>
            <label className="text-xs font-semibold text-gray-500 uppercase tracking-wide">Uhrzeit</label>
            <p className="text-sm text-gray-900 mt-1">{time}</p>
          </div>

          {roomDetails && roomDetails.workplaces && (
            <div>
              <label className="text-xs font-semibold text-gray-500 uppercase tracking-wide">Arbeitsplätze</label>
              <p className="text-sm text-gray-900 mt-1">{roomDetails.workplaces}</p>
            </div>
          )}

          {roomDetails && roomDetails.equipment && roomDetails.equipment.length > 0 && (
            <div>
              <label className="text-xs font-semibold text-gray-500 uppercase tracking-wide">Ausstattung</label>
              <div className="flex flex-wrap gap-1 mt-1">
                {roomDetails.equipment.map((eq: string) => (
                  <span key={eq} className="text-xs bg-gray-100 text-gray-700 px-2 py-1 rounded">
                    {eq}
                  </span>
                ))}
              </div>
            </div>
          )}

          <div>
            <label className="text-xs font-semibold text-gray-500 uppercase tracking-wide">Buchungs-ID</label>
            <p className="text-xs font-mono text-gray-500 mt-1">{booking.bookingId}</p>
          </div>
        </div>
      </div>
    </div>
  );
}
