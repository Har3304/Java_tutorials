package com.codewithmosh.if_statements;

public class Main {
    public static void main(String[] args) {
        int temp = 32;
        if (temp > 30){
            System.out.println("It's a hot day");
            System.out.println("Drink some water");
        }
        else if (temp > 20 && temp <= 30)
            System.out.println("Beautiful day!");
        else
            System.out.println("COld day");
    }
}
