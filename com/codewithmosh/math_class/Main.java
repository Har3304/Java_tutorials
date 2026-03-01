package com.codewithmosh.math_class;

public class Main {
    public static void main(String[] args) {
    int result = Math.round(1.1F);
    System.out.println(result);
    

    // Ceil    
    int result1 = Math.round(1.1F);
    System.out.println(result1);
    

    // Max
    Float result2 = Math.max(2.5F, 2.49F);
    System.out.println(result2);

    //Random
    Double result3 = Math.random(); //Number between 0 to 1
    System.out.println(result3);

    //Explicit casting Random
    int result4 = (int)(Math.random() * 100); //Number between 0 to 1
    System.out.println(result4);
    }
}
