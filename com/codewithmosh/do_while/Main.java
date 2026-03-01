package com.codewithmosh.do_while;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        do {
            System.out.println("Input: ");
            input = new Scanner(System.in).nextLine().toLowerCase();
            System.out.println(input);
        } while (!input.equals("quit"));
            
}
