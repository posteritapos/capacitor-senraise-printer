package com.posterita.capacitor.senraise;

import com.getcapacitor.Logger;

public class SenraisePrinter {

    public String echo(String value) {
        Logger.info("Echo", value);
        return value;
    }
}
