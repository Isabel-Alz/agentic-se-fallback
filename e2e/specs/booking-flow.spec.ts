import { test, expect } from '@playwright/test';
import { BookingsPage } from '../pages/BookingsPage';
import { LocationsPage } from '../pages/LocationsPage';
import { BookingModalPage } from '../pages/BookingModalPage';

test.describe('Booking Flow E2E', () => {
  let bookingsPage: BookingsPage;
  let locationsPage: LocationsPage;
  let bookingModalPage: BookingModalPage;

  test.beforeEach(async ({ page }) => {
    bookingsPage = new BookingsPage(page);
    locationsPage = new LocationsPage(page);
    bookingModalPage = new BookingModalPage(page);
  });

  test('should complete full booking flow from locations to bookings', async ({ page }) => {
    // 1. Buchungsübersicht öffnen
    await bookingsPage.goto();
    await bookingsPage.expectBookingsPageLoaded();

    // 2. Bisherige Buchungen merken
    const initialBookingCount = await bookingsPage.getBookingCount();
    console.log(`Initial booking count: ${initialBookingCount}`);

    // 3. Standard-Seite öffnen (Standorte-Seite)
    await locationsPage.goto();
    await locationsPage.expectLocationsPageLoaded();

    // 4. Standort auswählen
    const locationName = 'Monheim';
    await locationsPage.selectLocation(locationName);

    // Warte kurz bis das Detail-Panel geladen ist
    await page.waitForTimeout(500);

    // 5. Raum buchen Button klicken
    await locationsPage.clickBookRoomButton();
    await bookingModalPage.expectModalOpen();

    // 6. Datum auswählen (wähle morgen, um sicherzustellen dass Räume verfügbar sind)
    await bookingModalPage.selectDate(1);

    // 7. Raum auswählen (ersten verfügbaren Raum)
    await bookingModalPage.selectFirstAvailableRoom();
    await bookingModalPage.expectBookButtonEnabled();

    // 8. Buchen
    await bookingModalPage.clickBook();
    await bookingModalPage.expectSuccessMessage();

    // Warte bis Modal automatisch schließt (nach 2 Sekunden)
    await page.waitForTimeout(2500);
    await bookingModalPage.expectModalClosed();

    // 9. Buchungsübersicht öffnen
    await bookingsPage.navigateToBookings();
    await bookingsPage.expectBookingsPageLoaded();

    // 10. Verifizieren, dass neue Buchung existiert
    const finalBookingCount = await bookingsPage.getBookingCount();
    console.log(`Final booking count: ${finalBookingCount}`);

    // Erwarte, dass die Anzahl der Buchungen um 1 gestiegen ist
    expect(finalBookingCount).toBe(initialBookingCount + 1);

    // Optional: Verifiziere, dass die Buchung in der "Aktuelle & Zukünftige Buchungen" Sektion ist
    const upcomingBookings = await bookingsPage.getUpcomingBookings();
    expect(upcomingBookings.length).toBeGreaterThan(0);

    console.log('Booking flow completed successfully!');
  });

  test('should show validation when trying to book without selecting a room', async ({ page }) => {
    // Navigiere zur Standorte-Seite
    await locationsPage.goto();
    await locationsPage.expectLocationsPageLoaded();

    // Standort auswählen
    const locationName = 'Monheim';
    await locationsPage.selectLocation(locationName);
    await page.waitForTimeout(500);

    // Raum buchen Button klicken
    await locationsPage.clickBookRoomButton();
    await bookingModalPage.expectModalOpen();

    // Datum auswählen, aber KEINEN Raum auswählen
    await bookingModalPage.selectDate(1);

    // Der "Buchen" Button sollte deaktiviert sein
    await bookingModalPage.expectBookButtonDisabled();
  });

  test('should cancel booking flow', async ({ page }) => {
    // Navigiere zur Standorte-Seite
    await locationsPage.goto();
    await locationsPage.expectLocationsPageLoaded();

    // Standort auswählen
    const locationName = 'Monheim';
    await locationsPage.openBookingModalForLocation(locationName);
    await bookingModalPage.expectModalOpen();

    // Datum und Raum auswählen
    await bookingModalPage.selectDate(1);
    await bookingModalPage.selectFirstAvailableRoom();

    // Abbrechen statt Buchen
    await bookingModalPage.clickCancel();
    await bookingModalPage.expectModalClosed();

    // Verifiziere, dass wir noch auf der Standorte-Seite sind
    await expect(page).toHaveURL(/\/locations/);
  });
});
