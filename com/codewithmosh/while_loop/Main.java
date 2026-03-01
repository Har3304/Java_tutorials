package com.codewithmosh.while_loop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int i = 10;
        while (i > 1) {
            System.out.println("Not yet i is "+i);
            i--;
        }
        System.out.println("Finally i = 1");

        // String
        String input = "";
        while (!input.equals("quit")){
            System.out.println("Input: ");
            input = new Scanner(System.in).nextLine().toLowerCase();
            System.out.println(input);
        }
        
    }
}
