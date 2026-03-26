# Capacitor Senraise Printer Plugin

A high-performance Capacitor 8 Android plugin for the **Senraise Thermal Printer SDK**. This plugin allows you to send raw ESC/POS commands, printable text, and use pre-configured receipt templates on Senraise POS devices.

## Features
- ✅ **Raw ESC/POS Support**: Send complex byte arrays (Barcodes, Images, QR Codes) via Base64.
- ✅ **Text Printing**: Simple API to print UTF-8 encoded text.
- ✅ **Built-in Templates**: Quick methods to print standard retail and card payment receipts.
- ✅ **Capacitor 8 Ready**: Fully compatible with the latest Capacitor version.

## Installation

Install the package via npm or yarn:

```bash
npm install @posterita/capacitor-senraise-printer
# OR
yarn add @posterita/capacitor-senraise-printer
```

Sync the native Android project:

```bash
npx cap sync android
```

## Basic Usage

### Import the Plugin

```typescript
import { SenraisePrinter } from '@posterita/capacitor-senraise-printer';
```

### Printing Text

```typescript
const printHello = async () => {
  try {
    await SenraisePrinter.printText({ 
      text: "Hello Senraise!\nThis is a test print.\n\n\n" 
    });
    console.log("Success");
  } catch (err) {
    console.error("Print failed", err);
  }
};
```

### Printing Raw ESC/POS Commands

To print raw bytes (e.g., to initialize the printer or cut paper), you must pass a **Base64 encoded string**.

```typescript
// Example: ESC @ (Initialize) + GS V 0 (Full Cut)
const bytes = new Uint8Array([0x1B, 0x40, 0x1D, 0x56, 0x00]);
const base64Data = btoa(String.fromCharCode(...bytes));

await SenraisePrinter.printRaw({ data: base64Data });
```

### Using Built-in Demo Templates

These methods are perfect for testing the hardware or as a base for your own receipts.

```typescript
// Print the standard retail sample receipt
await SenraisePrinter.printSampleReceipt();

// Print a detailed card payment merchant copy
await SenraisePrinter.printCardPaymentReceipt();
```

---

## API Reference

<docgen-index>

* [`printRaw(...)`](#printraw)
* [`printText(...)`](#printtext)
* [`printSampleReceipt()`](#printsamplereceipt)
* [`printCardPaymentReceipt()`](#printcardpaymentreceipt)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### printRaw(...)

```typescript
printRaw(options: { data: string; }) => Promise<void>
```

Print a raw array of bytes (e.g. ESC/POS commands).

| Param         | Type                           | Description                      |
| ------------- | ------------------------------ | -------------------------------- |
| **`options`** | <code>{ data: string; }</code> | **data**: Base64 encoded string. |

--------------------


### printText(...)

```typescript
printText(options: { text: string; }) => Promise<void>
```

Print plain text using UTF-8 encoding.

| Param         | Type                           | Description            |
| ------------- | ------------------------------ | ---------------------- |
| **`options`** | <code>{ text: string; }</code> | **text**: String data. |

--------------------


### printSampleReceipt()

```typescript
printSampleReceipt() => Promise<void>
```

Print a pre-configured sample retail receipt containing:
- Store Header
- Itemized List
- CODE128 Barcode
- QR Code (Model 2)
- Paper Cut

--------------------


### printCardPaymentReceipt()

```typescript
printCardPaymentReceipt() => Promise<void>
```

Print a detailed Card Payment Receipt (Merchant Copy) containing:
- Terminal Details (MID/TID)
- Masked PAN & EMV Data (AID, ARQC, etc.)
- Total amounts
- Signature Line

--------------------

</docgen-api>

## Android Configuration

Ensure your `android/app/build.gradle` includes the Capacitor plugins:

```gradle
dependencies {
    implementation project(':posterita-capacitor-senraise-printer')
    // ...
}
```

The plugin automatically includes the `SrPrinter` SDK via the included `printer-release.aar` library.
