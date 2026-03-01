package com.codewithmosh.casting;

public class Main {
    public static void main(String[] args) {
        // Implicit casting
        // byte>short>int>long
        double x = 1.1;
        int y = (int)x + 2;
        System.out.println(y);

        // String to integer
        String x1 = "1";
        // Float.parseFloat(null)
        // Double.parseDouble(null)
        int y1 = Integer.parseInt(x1) + 2;
        System.out.println(y);
    }
}
