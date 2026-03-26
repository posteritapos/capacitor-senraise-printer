export interface SenraisePrinterPlugin {
  /**
   * Print a raw array of bytes (e.g. ESC/POS commands).
   * @param options.data Base64 encoded string of bytes.
   */
  printRaw(options: { data: string }): Promise<void>;

  /**
   * Print plain text.
   * @param options.text The text to print.
   */
  printText(options: { text: string }): Promise<void>;

  /**
   * Print a sample receipt (for testing).
   */
  printSampleReceipt(): Promise<void>;

  /**
   * Print a card payment receipt (for testing).
   */
  printCardPaymentReceipt(): Promise<void>;
}


