package com.codewithmosh.exercise_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("Enter x: ");
        int x = (int) (new Scanner(System.in).nextInt());
        if (x%2==0){
            System.out.println("Even Number");
        }
        else
            System.out.println("Odd number");
    }   
}
