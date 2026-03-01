package com.codewithmosh.arrays;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        numbers[0] = 1;
        numbers[1] = 2;
        numbers[2] = 3;
        System.out.println(Arrays.toString(numbers));
        int[] arr = {2, 3, 4, 5};
        System.out.println(arr.length);

        // Sorting arrays
        double[] unord = {3.24, 5.12, 11.91, 22.1};
        Arrays.sort(unord);
        System.out.println(Arrays.toString(unord));

    }   
}
