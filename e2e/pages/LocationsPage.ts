import { type Locator, type Page } from '@playwright/test';
import { BasePage } from './BasePage';

export class LocationsPage extends BasePage {
  readonly locationsHeading: Locator;
  readonly searchInput: Locator;
  readonly filterButton: Locator;

  constructor(page: Page) {
    super(page);
    this.locationsHeading = page.getByRole('heading', { name: 'Standorte', level: 2 });
    this.searchInput = page.getByPlaceholder('Standorte durchsuchen...');
    this.filterButton = page.getByRole('button', { name: 'Filter' });
  }

  async goto() {
    await this.page.goto('/locations');
    await this.waitForPageLoad();
  }

  async expectLocationsPageLoaded() {
    await this.page.waitForLoadState('networkidle');
    await this.locationsHeading.waitFor({ state: 'visible' });
  }

  /**
   * Selects a location by its name
   * @param locationName The name of the location to select (e.g., "Monheim")
   */
  async selectLocation(locationName: string) {
    // The location card contains the name in an h3 element within the card
    // We need to find the clickable card container
    const locationCard = this.page.locator(`div.bg-white:has(h3:text("${locationName}"))`).first();
    await locationCard.click();

    // Wait for location detail panel to load
    await this.page.waitForTimeout(1000);
  }

  /**
   * Clicks the "Raum buchen" button in the location detail panel
   */
  async clickBookRoomButton() {
    const bookRoomButton = this.page.getByRole('button', { name: /Raum buchen/i });
    await bookRoomButton.click();

    // Wait for booking modal to open
    await this.page.waitForTimeout(500);
  }

  /**
   * Opens the booking modal for a specific location
   * @param locationName The name of the location
   */
  async openBookingModalForLocation(locationName: string) {
    await this.selectLocation(locationName);
    await this.clickBookRoomButton();
  }
}
