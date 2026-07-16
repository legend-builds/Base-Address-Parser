package com.legend;

import java.util.regex.Pattern;

public class Parser {
    // الگوی استاندارد آدرس‌های هگزادسیمال اتریوم و لایه‌های دوم (مانند Base)
    private static final Pattern ADDRESS_PATTERN = Pattern.compile("^0x[a-fA-F0-9]{40}$");

    public static boolean isValidBaseAddress(String address) {
        if (address == null) {
            return false;
        }
        return ADDRESS_PATTERN.matcher(address).matches();
    }

    public static void main(String[] args) {
        String testAddress = "0xd980adf99bd2c5343e0df317056ca695e00b5921"; // نمونه آدرس فعال بیس
        System.out.println("Analyzing on-chain address validity...");
        
        if (isValidBaseAddress(testAddress)) {
            System.out.println("Address: " + testAddress + " -> VALID EVM/BASE ADDRESS");
        } else {
            System.out.println("Address: " + testAddress + " -> INVALID ADDRESS");
        }
    }
}