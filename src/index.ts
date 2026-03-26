import { registerPlugin } from '@capacitor/core';

import type { SenraisePrinterPlugin } from './definitions';

const SenraisePrinter = registerPlugin<SenraisePrinterPlugin>('SenraisePrinter', {
  web: () => import('./web').then((m) => new m.SenraisePrinterWeb()),
});

export * from './definitions';
export { SenraisePrinter };
