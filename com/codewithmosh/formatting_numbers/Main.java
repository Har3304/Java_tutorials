package com.codewithmosh.formatting_numbers;

import java.text.NumberFormat;

public class Main {
    public static void main(String[] args) {
        // Currency format
        NumberFormat currency = NumberFormat.getCurrencyInstance();
        String result = currency.format(12345533.88);
        System.out.println(result);
        

        // Percentage format
        NumberFormat percent = NumberFormat.getPercentInstance();
        String result1 = percent.format(12345533.88);
        System.out.println(result1);
        }
}
