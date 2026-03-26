export interface SenraisePrinterPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
}
