package com.swaglabs.utils;

public class PriceReader {

    public static double read(String text) {
        if (text == null || !text.contains("$")) {
            throw new IllegalArgumentException(
                    "Invalid price: " + text
            );
        }

        String price = text.substring(
                text.indexOf('$') + 1
        ).trim();

        return Double.parseDouble(price);
    }

    public static double round2(double value) {
        return Math.round(value * 100) / 100.0;
    }
}
