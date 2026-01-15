import { type Locator, type Page, expect } from '@playwright/test';

export class BookingModalPage {
  readonly page: Page;
  readonly modalDialog: Locator;
  readonly modalTitle: Locator;
  readonly datePickerBar: Locator;
  readonly roomCards: Locator;
  readonly bookButton: Locator;
  readonly cancelButton: Locator;
  readonly successMessage: Locator;
  readonly errorMessage: Locator;

  constructor(page: Page) {
    this.page = page;
    this.modalDialog = page.getByRole('dialog');
    this.modalTitle = this.modalDialog.getByRole('heading', { level: 2 });
    this.datePickerBar = this.modalDialog.locator('.space-y-6').first();
    this.roomCards = this.modalDialog.locator('[role="button"]').filter({ hasText: /Arbeitsplätze/i });
    this.bookButton = this.modalDialog.getByRole('button', { name: /Buchen/i });
    this.cancelButton = this.modalDialog.getByRole('button', { name: /Abbrechen/i });
    this.successMessage = this.modalDialog.locator('.bg-green-50');
    this.errorMessage = this.modalDialog.locator('.bg-red-50');
  }

  async expectModalOpen() {
    await this.modalDialog.waitFor({ state: 'visible' });
  }

  async expectModalClosed() {
    await this.modalDialog.waitFor({ state: 'hidden' });
  }

  /**
   * Selects a date from the date picker bar
   * @param dateOffset Number of days from today (0 = today, 1 = tomorrow, etc.)
   */
  async selectDate(dateOffset: number = 0) {
    // The date picker bar has previous/next day buttons (ChevronLeft/ChevronRight)
    // We'll click the next day button (ChevronRight) to navigate forward

    for (let i = 0; i < dateOffset; i++) {
      const nextDayButton = this.modalDialog.getByRole('button').filter({ has: this.page.locator('svg.lucide-chevron-right') });
      await nextDayButton.click();

      // Wait a bit for the UI to update
      await this.page.waitForTimeout(300);
    }

    // Wait for room availability to load
    await this.page.waitForTimeout(500);
  }

  /**
   * Selects a room by its name
   * @param roomName The name of the room to select
   */
  async selectRoom(roomName: string) {
    const roomCard = this.modalDialog.locator(`text=${roomName}`).locator('..').locator('..');
    await roomCard.click();
  }

  /**
   * Selects the first available room
   */
  async selectFirstAvailableRoom() {
    // Look for a room card that doesn't have "Nicht verfügbar" badge
    const availableRoomCard = this.modalDialog.locator('[role="button"]').filter({
      hasNot: this.modalDialog.locator('text=Nicht verfügbar')
    }).first();

    await availableRoomCard.click();
  }

  /**
   * Clicks the book button
   */
  async clickBook() {
    await this.bookButton.click();
  }

  /**
   * Clicks the cancel button
   */
  async clickCancel() {
    await this.cancelButton.click();
  }

  /**
   * Expects the success message to be visible
   */
  async expectSuccessMessage() {
    await this.successMessage.waitFor({ state: 'visible' });
  }

  /**
   * Expects the error message to be visible
   */
  async expectErrorMessage() {
    await this.errorMessage.waitFor({ state: 'visible' });
  }

  /**
   * Expects the book button to be enabled
   */
  async expectBookButtonEnabled() {
    await expect(this.bookButton).toBeEnabled();
  }

  /**
   * Expects the book button to be disabled
   */
  async expectBookButtonDisabled() {
    await expect(this.bookButton).toBeDisabled();
  }

  /**
   * Complete booking flow: select date, select room, and book
   * @param dateOffset Number of days from today (0 = today, 1 = tomorrow, etc.)
   * @param roomName Optional room name. If not provided, selects first available room
   */
  async completeBooking(dateOffset: number = 1, roomName?: string) {
    await this.selectDate(dateOffset);

    if (roomName) {
      await this.selectRoom(roomName);
    } else {
      await this.selectFirstAvailableRoom();
    }

    await this.clickBook();
    await this.expectSuccessMessage();

    // Wait for modal to auto-close (it closes after 2 seconds on success)
    await this.page.waitForTimeout(2500);
    await this.expectModalClosed();
  }
}
