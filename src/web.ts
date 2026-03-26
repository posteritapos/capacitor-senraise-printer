import { WebPlugin } from '@capacitor/core';

import type { SenraisePrinterPlugin } from './definitions';

export class SenraisePrinterWeb extends WebPlugin implements SenraisePrinterPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }
}
