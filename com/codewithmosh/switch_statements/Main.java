package com.codewithmosh.switch_statements;

public class Main {
    public static void main(String[] args) {
        String role = "Admin";
        switch(role){
            case "Admin":
                System.out.println("He is Admin!");
                break;
            case "Moderator":
                System.out.println("He is a moderator");
                break;
            default:
                System.out.println("He is a guest");
        }
    }
}
