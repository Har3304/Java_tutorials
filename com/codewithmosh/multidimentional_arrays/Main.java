package com.codewithmosh.multidimentional_arrays;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[][]numbers = {{1, 2, 4}, {4, 2, 5}};
        numbers[0][0] = 2;
        System.out.println(Arrays.deepToString(numbers));
    }
}
