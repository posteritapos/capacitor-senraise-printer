import { WebPlugin } from '@capacitor/core';

import type { SenraisePrinterPlugin } from './definitions';

export class SenraisePrinterWeb extends WebPlugin implements SenraisePrinterPlugin {
  async printRaw(options: { data: string }): Promise<void> {
    console.error('printRaw not implemented on web', options);
    throw this.unimplemented('Not implemented on web.');
  }

  async printText(options: { text: string }): Promise<void> {
    console.error('printText not implemented on web', options);
    throw this.unimplemented('Not implemented on web.');
  }

  async printSampleReceipt(): Promise<void> {
    console.error('printSampleReceipt not implemented on web');
    throw this.unimplemented('Not implemented on web.');
  }

  async printCardPaymentReceipt(): Promise<void> {
    console.error('printCardPaymentReceipt not implemented on web');
    throw this.unimplemented('Not implemented on web.');
  }
}


