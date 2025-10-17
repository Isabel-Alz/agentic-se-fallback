import { test, expect } from '@playwright/test';

/**
 * E2E tests for room booking functionality (CLVN-016)
 *
 * Prerequisites:
 * - Backend must be running on localhost:8080
 * - Frontend dev server running on localhost:5173
 */

test.describe('Room Booking', () => {
  test.beforeEach(async ({ page }) => {
    // Navigate to the home page
    await page.goto('/');

    // Wait for the app to load
    await page.waitForLoadState('networkidle');
  });

  test('should open booking modal when clicking on a location card', async ({ page }) => {
    // Find and click on a location card (e.g., Monheim)
    const locationCard = page.locator('text=Monheim').first();
    await expect(locationCard).toBeVisible();
    await locationCard.click();

    // Verify booking modal is open
    await expect(page.locator('text=Buchung für')).toBeVisible();
    await expect(page.locator('button:has-text("Buchen")')).toBeVisible();
    await expect(page.locator('button:has-text("Abbrechen")')).toBeVisible();
  });

  test('should display rooms in the booking modal', async ({ page }) => {
    // Open booking modal
    const locationCard = page.locator('text=Monheim').first();
    await locationCard.click();

    // Wait for rooms to load
    await page.waitForTimeout(1000);

    // Verify rooms are displayed (should have room cards)
    const roomCards = page.locator('[role="button"]').filter({ hasText: /Personen/ });
    await expect(roomCards.first()).toBeVisible();
  });

  test('should enable booking button when room is selected', async ({ page }) => {
    // Open booking modal
    const locationCard = page.locator('text=Monheim').first();
    await locationCard.click();

    // Wait for rooms to load
    await page.waitForTimeout(1000);

    // Initially, booking button should be disabled
    const bookButton = page.locator('button:has-text("Buchen")');
    await expect(bookButton).toBeDisabled();

    // Select a room
    const firstRoom = page.locator('[role="button"]').filter({ hasText: /Personen/ }).first();
    await firstRoom.click();

    // Now booking button should be enabled
    await expect(bookButton).toBeEnabled();
  });

  test('should show loading state when submitting booking', async ({ page }) => {
    // Open booking modal
    const locationCard = page.locator('text=Monheim').first();
    await locationCard.click();

    // Wait for rooms to load
    await page.waitForTimeout(1000);

    // Select a room
    const firstRoom = page.locator('[role="button"]').filter({ hasText: /Personen/ }).first();
    await firstRoom.click();

    // Click booking button
    const bookButton = page.locator('button:has-text("Buchen")');
    await bookButton.click();

    // Should show loading state
    await expect(page.locator('text=Wird gebucht...')).toBeVisible({ timeout: 1000 });
  });

  test('should show success message when booking succeeds', async ({ page }) => {
    // Mock successful API response
    await page.route('**/api/rooms/*/bookings', async (route) => {
      await route.fulfill({
        status: 200,
        contentType: 'application/json',
        body: JSON.stringify({
          bookingId: 'test-booking-123',
          roomId: 'room-001',
          employeeId: 'sweber',
          startTime: '2025-10-17T09:00:00',
          endTime: '2025-10-17T18:00:00',
          status: 'CONFIRMED',
        }),
      });
    });

    // Open booking modal
    const locationCard = page.locator('text=Monheim').first();
    await locationCard.click();

    // Wait for rooms to load
    await page.waitForTimeout(1000);

    // Select a room
    const firstRoom = page.locator('[role="button"]').filter({ hasText: /Personen/ }).first();
    await firstRoom.click();

    // Click booking button
    const bookButton = page.locator('button:has-text("Buchen")');
    await bookButton.click();

    // Should show success message with booking ID
    await expect(page.locator('text=Buchung erfolgreich erstellt! Buchungs-ID: test-booking-123')).toBeVisible();

    // Modal should close after 2 seconds
    await page.waitForTimeout(2500);
    await expect(page.locator('text=Buchung für')).not.toBeVisible();
  });

  test('should show error message when booking fails with 409 conflict', async ({ page }) => {
    // Mock error response for double booking
    await page.route('**/api/rooms/*/bookings', async (route) => {
      await route.fulfill({
        status: 409,
        contentType: 'application/json',
        body: JSON.stringify({
          error: 'Conflict',
          message: 'Dieser Raum ist für den gewählten Zeitraum bereits gebucht',
          timestamp: new Date().toISOString(),
        }),
      });
    });

    // Open booking modal
    const locationCard = page.locator('text=Monheim').first();
    await locationCard.click();

    // Wait for rooms to load
    await page.waitForTimeout(1000);

    // Select a room
    const firstRoom = page.locator('[role="button"]').filter({ hasText: /Personen/ }).first();
    await firstRoom.click();

    // Click booking button
    const bookButton = page.locator('button:has-text("Buchen")');
    await bookButton.click();

    // Should show error message
    await expect(page.locator('text=Dieser Raum ist für den gewählten Zeitraum bereits gebucht')).toBeVisible();

    // Modal should NOT close
    await page.waitForTimeout(1000);
    await expect(page.locator('text=Buchung für')).toBeVisible();
  });

  test('should show error message when booking fails with 404 not found', async ({ page }) => {
    // Mock 404 error response
    await page.route('**/api/rooms/*/bookings', async (route) => {
      await route.fulfill({
        status: 404,
        contentType: 'application/json',
        body: JSON.stringify({
          error: 'Not Found',
          message: 'Raum nicht gefunden',
          timestamp: new Date().toISOString(),
        }),
      });
    });

    // Open booking modal
    const locationCard = page.locator('text=Monheim').first();
    await locationCard.click();

    // Wait for rooms to load
    await page.waitForTimeout(1000);

    // Select a room
    const firstRoom = page.locator('[role="button"]').filter({ hasText: /Personen/ }).first();
    await firstRoom.click();

    // Click booking button
    const bookButton = page.locator('button:has-text("Buchen")');
    await bookButton.click();

    // Should show error message
    await expect(page.locator('text=Raum nicht gefunden')).toBeVisible();
  });

  test('should clear error message when selecting different date', async ({ page }) => {
    // Mock error response
    await page.route('**/api/rooms/*/bookings', async (route) => {
      await route.fulfill({
        status: 409,
        contentType: 'application/json',
        body: JSON.stringify({
          error: 'Conflict',
          message: 'Dieser Raum ist für den gewählten Zeitraum bereits gebucht',
          timestamp: new Date().toISOString(),
        }),
      });
    });

    // Open booking modal
    const locationCard = page.locator('text=Monheim').first();
    await locationCard.click();

    // Wait for rooms to load
    await page.waitForTimeout(1000);

    // Select a room
    const firstRoom = page.locator('[role="button"]').filter({ hasText: /Personen/ }).first();
    await firstRoom.click();

    // Click booking button to trigger error
    const bookButton = page.locator('button:has-text("Buchen")');
    await bookButton.click();

    // Should show error message
    await expect(page.locator('text=Dieser Raum ist für den gewählten Zeitraum bereits gebucht')).toBeVisible();

    // Change date (click on a date button in the date picker)
    const tomorrow = new Date();
    tomorrow.setDate(tomorrow.getDate() + 1);

    // Try to find and click tomorrow's date button
    // Note: This is simplified - actual selector might need adjustment based on UI
    const dateButtons = page.locator('button[name="day"]');
    const tomorrowButton = dateButtons.filter({ hasText: tomorrow.getDate().toString() }).first();
    if (await tomorrowButton.isVisible()) {
      await tomorrowButton.click();
    }

    // Error message should be cleared
    await page.waitForTimeout(500);
    await expect(page.locator('text=Dieser Raum ist für den gewählten Zeitraum bereits gebucht')).not.toBeVisible();
  });

  test('should close modal and reset state when clicking cancel', async ({ page }) => {
    // Open booking modal
    const locationCard = page.locator('text=Monheim').first();
    await locationCard.click();

    // Wait for rooms to load
    await page.waitForTimeout(1000);

    // Select a room
    const firstRoom = page.locator('[role="button"]').filter({ hasText: /Personen/ }).first();
    await firstRoom.click();

    // Click cancel button
    const cancelButton = page.locator('button:has-text("Abbrechen")');
    await cancelButton.click();

    // Modal should be closed
    await expect(page.locator('text=Buchung für')).not.toBeVisible();
  });
});
