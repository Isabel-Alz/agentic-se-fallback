import { useState } from 'react';
import { useCreateBooking } from '@/hooks/use-create-booking';
import { Button } from '@/components/ui/button';
import { 
  Dialog, 
  DialogContent, 
  DialogHeader, 
  DialogTitle, 
  DialogDescription,
  DialogFooter 
} from '@/components/ui/dialog';
import { DatePickerBar } from './date-picker-bar';
import { RoomOverview } from './room-overview';

import type { Location, Room } from '@/types/location';

interface BookingModalProps {
  isOpen: boolean;
  onClose: () => void;
  location: Location;
}

export function BookingModal({ isOpen, onClose, location }: BookingModalProps) {
  const [selectedDate, setSelectedDate] = useState<Date>(new Date());
  const [selectedRoom, setSelectedRoom] = useState<Room | undefined>();
  const [errorMessage, setErrorMessage] = useState<string | null>(null);
  const [successMessage, setSuccessMessage] = useState<string | null>(null);

  const fullDaySlot = { start: '09:00', end: '18:00' };
  const { mutate: book, isPending } = useCreateBooking({
    onSuccess: (data) => {
      setErrorMessage(null);
      setSuccessMessage(`Buchung erfolgreich erstellt! Buchungs-ID: ${data.bookingId}`);

      // Close dialog after 2 seconds
      setTimeout(() => {
        setSelectedDate(new Date());
        setSelectedRoom(undefined);
        setSuccessMessage(null);
        onClose();
      }, 2000);
    },
    onError: (error) => {
      console.error('Booking failed:', error);
      setSuccessMessage(null);
      setErrorMessage(error.message || 'Ein unerwarteter Fehler ist aufgetreten');
    },
  });

  const handleDateSelect = (date: Date) => {
    setSelectedDate(date);
    // Reset room selection when date changes
    setSelectedRoom(undefined);
    setErrorMessage(null);
    setSuccessMessage(null);
  };

  const handleRoomSelect = (room: Room) => {
    setSelectedRoom(room);
    setErrorMessage(null);
    setSuccessMessage(null);
  };

  const handleCancel = () => {
    setSelectedDate(new Date());
    setSelectedRoom(undefined);
    setErrorMessage(null);
    setSuccessMessage(null);

    onClose();
  };

  const handleBook = () => {
    if (selectedDate && selectedRoom) {
      book({
        locationId: location.id,
        date: selectedDate,
        resourceType: 'room',
        resourceId: selectedRoom.id,
        timeSlot: fullDaySlot,
      });
    }
  };

  return (
    <Dialog open={isOpen} onOpenChange={onClose}>
      <DialogContent className="!max-w-[90vw] w-[90vw] max-h-[90vh] overflow-hidden sm:!max-w-[90vw]">
        <DialogHeader>
          <DialogTitle>
            Buchung für {location.name}
          </DialogTitle>
          <DialogDescription>
            Standort: {location.address.city} • Kapazität: {location.capacity} Arbeitsplätze
          </DialogDescription>
        </DialogHeader>
        
        <div className="space-y-6">
          <DatePickerBar
            selectedDate={selectedDate}
            onDateSelect={handleDateSelect}
          />

          <div className="overflow-y-auto max-h-[500px] min-h-[300px]">
            <RoomOverview
              location={location}
              selectedDate={selectedDate}
              timeSlot={fullDaySlot}
              selectedRoom={selectedRoom}
              onRoomSelect={handleRoomSelect}
            />
          </div>
        </div>

        <DialogFooter>
          <div className="w-full">
            {errorMessage && (
              <div className="mb-4 p-3 bg-red-50 border border-red-200 rounded text-red-800 text-sm">
                {errorMessage}
              </div>
            )}
            {successMessage && (
              <div className="mb-4 p-3 bg-green-50 border border-green-200 rounded text-green-800 text-sm">
                {successMessage}
              </div>
            )}
            <div className="flex justify-end gap-2">
              <Button
                variant="outline"
                onClick={handleCancel}
                disabled={isPending}
              >
                Abbrechen
              </Button>
              <Button
                onClick={handleBook}
                disabled={!selectedRoom || isPending}
              >
                {isPending ? 'Wird gebucht...' : 'Buchen'}
              </Button>
            </div>
          </div>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}