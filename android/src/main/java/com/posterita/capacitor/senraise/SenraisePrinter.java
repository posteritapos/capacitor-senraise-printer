package com.posterita.capacitor.senraise;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class SenraisePrinter {

    private static final Charset CS = StandardCharsets.UTF_8;

    public byte[] sampleReceipt() {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            // Initialize
            out.write(new byte[] { 0x1B, 0x40 }); // ESC @

            // Set line spacing (optional)
            out.write(new byte[] { 0x1B, 0x33, 0x18 }); // ESC 3 n (n=24)

            // Center + bold + double size for header
            out.write(new byte[] { 0x1B, 0x61, 0x01 }); // ESC a 1 (center)
            out.write(new byte[] { 0x1B, 0x45, 0x01 }); // ESC E 1 (bold on)
            out.write(new byte[] { 0x1D, 0x21, 0x11 }); // GS ! 0x11 (2x width, 2x height)
            out.write("MY STORE\n".getBytes(CS));

            // Normal size, bold off
            out.write(new byte[] { 0x1D, 0x21, 0x00 }); // GS ! 0 (normal)
            out.write(new byte[] { 0x1B, 0x45, 0x00 }); // ESC E 0 (bold off)
            out.write("Cash Sale\n".getBytes(CS));

            // Left align for body
            out.write(new byte[] { 0x1B, 0x61, 0x00 }); // ESC a 0 (left)
            out.write("--------------------------------\n".getBytes(CS));
            out.write("Date: 2026-03-03  14:25\n".getBytes(CS));
            out.write("Receipt: 000123\n".getBytes(CS));
            out.write("Cashier: Praveen\n".getBytes(CS));
            out.write("--------------------------------\n".getBytes(CS));

            // Items (simple fixed-width text)
            out.write("Item            Qty    Amount\n".getBytes(CS));
            out.write("--------------------------------\n".getBytes(CS));
            out.write("Coffee          2      10.00\n".getBytes(CS));
            out.write("Cake            1       5.00\n".getBytes(CS));
            out.write("--------------------------------\n".getBytes(CS));

            // Total emphasized
            out.write(new byte[] { 0x1B, 0x45, 0x01 }); // bold on
            out.write("TOTAL                  15.00\n".getBytes(CS));
            out.write(new byte[] { 0x1B, 0x45, 0x00 }); // bold off

            out.write("\nThank you!\n".getBytes(CS));

            // Barcode (CODE128)
            out.write(new byte[] { 0x1B, 0x61, 0x01 }); // center
            out.write(new byte[] { 0x1D, 0x68, 0x64 }); // GS h n (barcode height = 100)
            out.write(new byte[] { 0x1D, 0x77, 0x02 }); // GS w n (module width = 2)
            out.write(new byte[] { 0x1D, 0x48, 0x02 }); // GS H n (HRI below)
            out.write(new byte[] { 0x1D, 0x6B, 0x49, 0x0A }); // GS k m n (m=73 CODE128, n=10 bytes)
            out.write("ABC1234567".getBytes(CS)); // 10 chars

            out.write("\n\n".getBytes(CS));

            // QR Code (Model 2)
            String qrData = "https://example.com/pay?id=000123";
            byte[] qrBytes = qrData.getBytes(CS);
            int storeLen = qrBytes.length + 3;
            byte pL = (byte) (storeLen & 0xFF);
            byte pH = (byte) ((storeLen >> 8) & 0xFF);

            // Select model: 2
            out.write(new byte[] { 0x1D, 0x28, 0x6B, 0x04, 0x00, 0x31, 0x41, 0x32, 0x00 });
            // Set module size: 6
            out.write(new byte[] { 0x1D, 0x28, 0x6B, 0x03, 0x00, 0x31, 0x43, 0x06 });
            // Set error correction: 48(L),49(M),50(Q),51(H) => use M (49)
            out.write(new byte[] { 0x1D, 0x28, 0x6B, 0x03, 0x00, 0x31, 0x45, 0x31 });
            // Store data
            out.write(new byte[] { 0x1D, 0x28, 0x6B, pL, pH, 0x31, 0x50, 0x30 });
            out.write(qrBytes);
            // Print QR
            out.write(new byte[] { 0x1D, 0x28, 0x6B, 0x03, 0x00, 0x31, 0x51, 0x30 });

            out.write("\n\n".getBytes(CS));

            // Feed and cut
            out.write(new byte[] { 0x1B, 0x64, 0x06 }); // ESC d n (feed 6 lines)
            out.write(new byte[] { 0x1D, 0x56, 0x00 }); // GS V 0 (full cut)

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] cardPaymentReceipt() {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            // Initialize
            out.write(new byte[] { 0x1B, 0x40 });

            // Line spacing (optional)
            out.write(new byte[] { 0x1B, 0x33, 0x18 });

            // Center, bold, double size: store name
            out.write(new byte[] { 0x1B, 0x61, 0x01 }); // ESC a 1
            out.write(new byte[] { 0x1B, 0x45, 0x01 }); // ESC E 1
            out.write(new byte[] { 0x1D, 0x21, 0x11 }); // GS ! 0x11
            out.write("MY STORE LTD\n".getBytes(CS));

            // Normal size, bold off
            out.write(new byte[] { 0x1D, 0x21, 0x00 }); // normal
            out.write(new byte[] { 0x1B, 0x45, 0x00 }); // bold off
            out.write("MERCHANT COPY\n".getBytes(CS));

            out.write("\n".getBytes(CS));

            // Left align details
            out.write(new byte[] { 0x1B, 0x61, 0x00 }); // ESC a 0
            out.write("--------------------------------\n".getBytes(CS));
            out.write("Date: 2026-03-03   Time: 14:25\n".getBytes(CS));
            out.write("MID : 123456789012345\n".getBytes(CS));
            out.write("TID : T1234567\n".getBytes(CS));
            out.write("Batch: 000012   Trace: 000123\n".getBytes(CS));
            out.write("--------------------------------\n".getBytes(CS));

            // Transaction header
            out.write(new byte[] { 0x1B, 0x45, 0x01 }); // bold on
            out.write("SALE (CHIP)\n".getBytes(CS));
            out.write(new byte[] { 0x1B, 0x45, 0x00 }); // bold off

            out.write("\n".getBytes(CS));

            // Card info (masked PAN etc.)
            out.write("Card: VISA\n".getBytes(CS));
            out.write("PAN : 4111********1111\n".getBytes(CS));
            out.write("Exp : **/**\n".getBytes(CS));
            out.write("Entry Mode: CHIP\n".getBytes(CS));

            // EMV data (examples)
            out.write("\n".getBytes(CS));
            out.write("AID : A0000000031010\n".getBytes(CS));
            out.write("ARQC: 5F2C8E3A91B8D44C\n".getBytes(CS)); // optional if your terminal provides it
            out.write("TC  : 9A1B2C3D4E5F6789\n".getBytes(CS));
            out.write("TVR : 8000048000\n".getBytes(CS));
            out.write("TSI : E800\n".getBytes(CS));

            out.write("--------------------------------\n".getBytes(CS));

            // Amounts
            out.write("Amount:                 15.00\n".getBytes(CS));
            out.write("Tip   :                  0.00\n".getBytes(CS));
            out.write(new byte[] { 0x1B, 0x45, 0x01 }); // bold
            out.write("TOTAL :                 15.00\n".getBytes(CS));
            out.write(new byte[] { 0x1B, 0x45, 0x00 }); // bold off

            out.write("--------------------------------\n".getBytes(CS));

            // Authorization result
            out.write("Auth Code: 123456\n".getBytes(CS));
            out.write("Resp Code: 00 (APPROVED)\n".getBytes(CS));

            out.write("\n".getBytes(CS));

            // Optional signature line (usually only for magstripe / fallback / high value)
            out.write("SIGNATURE:\n".getBytes(CS));
            out.write("\n".getBytes(CS));
            out.write("______________________________\n".getBytes(CS));
            out.write("I agree to pay the above total.\n".getBytes(CS));

            out.write("\n".getBytes(CS));

            // Thank you
            out.write(new byte[] { 0x1B, 0x61, 0x01 }); // center
            out.write("THANK YOU\n".getBytes(CS));
            out.write("Customer Service: +230 123 4567\n".getBytes(CS));

            // Feed + cut
            out.write(new byte[] { 0x1B, 0x64, 0x06 }); // ESC d 6 (feed)
            out.write(new byte[] { 0x1D, 0x56, 0x00 }); // GS V 0 (full cut)

            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

