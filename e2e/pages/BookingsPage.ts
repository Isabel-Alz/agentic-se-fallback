import { type Locator, type Page } from '@playwright/test';
import { BasePage } from './BasePage';

export class BookingsPage extends BasePage {
  readonly bookingsHeading: Locator;
  readonly bookingsList: Locator;
  readonly upcomingBookingsSection: Locator;
  readonly pastBookingsSection: Locator;

  constructor(page: Page) {
    super(page);
    this.bookingsHeading = page.getByRole('heading', { name: 'Meine Buchungen', level: 2 });
    this.bookingsList = page.locator('.space-y-6');
    this.upcomingBookingsSection = page.locator('text=Aktuelle & Zukünftige Buchungen');
    this.pastBookingsSection = page.locator('text=Vergangene Buchungen');
  }

  async goto() {
    await this.page.goto('/bookings');
    await this.waitForPageLoad();
  }

  async expectBookingsPageLoaded() {
    await this.page.waitForLoadState('networkidle');
    await this.bookingsHeading.waitFor({ state: 'visible' });
  }

  /**
   * Gets all booking items from the upcoming bookings section
   * @returns Array of booking items with text content
   */
  async getUpcomingBookings(): Promise<string[]> {
    const upcomingSection = this.page.locator('h3:has-text("Aktuelle & Zukünftige Buchungen")').locator('..').locator('..');
    const bookingItems = upcomingSection.locator('li');
    const count = await bookingItems.count();

    const bookings: string[] = [];
    for (let i = 0; i < count; i++) {
      const text = await bookingItems.nth(i).textContent();
      if (text) {
        bookings.push(text);
      }
    }

    return bookings;
  }

  /**
   * Gets all booking items from the page
   * @returns Array of booking items with text content
   */
  async getAllBookings(): Promise<string[]> {
    const bookingItems = this.page.locator('li a');
    const count = await bookingItems.count();

    const bookings: string[] = [];
    for (let i = 0; i < count; i++) {
      const text = await bookingItems.nth(i).textContent();
      if (text) {
        bookings.push(text);
      }
    }

    return bookings;
  }

  /**
   * Checks if a specific booking exists by room name
   * @param roomName The name of the room to look for
   * @returns true if the booking exists
   */
  async hasBookingForRoom(roomName: string): Promise<boolean> {
    const bookingItem = this.page.locator(`li a:has-text("${roomName}")`);
    return await bookingItem.count() > 0;
  }

  /**
   * Gets the count of all bookings
   * @returns Number of bookings
   */
  async getBookingCount(): Promise<number> {
    const bookingItems = this.page.locator('li a');
    return await bookingItems.count();
  }
}
