package com.posterita.capacitor.senraise;

import android.util.Base64;
import com.getcapacitor.Logger;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.sr.SrPrinter;

import java.nio.charset.StandardCharsets;

@CapacitorPlugin(name = "SenraisePrinter")
public class SenraisePrinterPlugin extends Plugin {

    private SenraisePrinter implementation = new SenraisePrinter();

    @PluginMethod
    public void printRaw(PluginCall call) {
        String dataBase64 = call.getString("data");
        if (dataBase64 == null) {
            call.reject("Must provide 'data' in base64 format");
            return;
        }

        try {
            byte[] data = Base64.decode(dataBase64, Base64.DEFAULT);
            SrPrinter.getInstance(getContext()).printEpson(data);
            call.resolve();
        } catch (Exception e) {
            Logger.error("SenraisePrinter", "Failed to print raw data", e);
            call.reject("Printing failed: " + e.getLocalizedMessage());
        }
    }

    @PluginMethod
    public void printText(PluginCall call) {
        String text = call.getString("text");
        if (text == null) {
            call.reject("Must provide 'text'");
            return;
        }

        try {
            byte[] data = text.getBytes(StandardCharsets.UTF_8);
            SrPrinter.getInstance(getContext()).printEpson(data);
            call.resolve();
        } catch (Exception e) {
            Logger.error("SenraisePrinter", "Failed to print text", e);
            call.reject("Printing failed: " + e.getLocalizedMessage());
        }
    }

    @PluginMethod
    public void printSampleReceipt(PluginCall call) {
        try {
            byte[] data = implementation.sampleReceipt();
            SrPrinter.getInstance(getContext()).printEpson(data);
            call.resolve();
        } catch (Exception e) {
            Logger.error("SenraisePrinter", "Failed to print sample receipt", e);
            call.reject("Printing failed: " + e.getLocalizedMessage());
        }
    }

    @PluginMethod
    public void printCardPaymentReceipt(PluginCall call) {
        try {
            byte[] data = implementation.cardPaymentReceipt();
            SrPrinter.getInstance(getContext()).printEpson(data);
            call.resolve();
        } catch (Exception e) {
            Logger.error("SenraisePrinter", "Failed to print card payment receipt", e);
            call.reject("Printing failed: " + e.getLocalizedMessage());
        }
    }
}


