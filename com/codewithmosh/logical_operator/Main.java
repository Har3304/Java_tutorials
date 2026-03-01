package com.codewithmosh.logical_operator;

public class Main {
    public static void main(String[] args) {
        // And
        int temperature = 22;
        boolean isWarm = temperature > 20 && temperature < 30;
        System.out.println(isWarm);

        // Or
        // boolean hasHighIncome = false;
        // boolean hasGoodCredit = false;
        // boolean isEligible = hasHighIncome || hasGoodCredit;
        // System.out.println(isEligible);

        // Not
        boolean hasHighIncome = false;
        boolean hasGoodCredit = true;
        boolean isCriminal = false;
        boolean isEligible = hasHighIncome || hasGoodCredit && !isCriminal;
        System.out.println(isEligible);
    }
}
