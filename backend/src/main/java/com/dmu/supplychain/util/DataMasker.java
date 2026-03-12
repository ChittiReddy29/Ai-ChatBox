package com.dmu.supplychain.util;

public class DataMasker {

    public static String maskSensitiveData(String data) {
        if (data == null) return null;
        // Simple regex to mask emails or potential bank accounts
        return data.replaceAll("(?<=.{3}).(?=.*@)", "*")
                   .replaceAll("\\b\\d{10,16}\\b", "****-****-****");
    }
}
