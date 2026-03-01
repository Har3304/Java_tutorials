package com.codewithmosh.strings;

public class Main {
    public static void main(String[] args) {
        String message = new String("Hello world!");
        String message_1 = "Hello Henry" + "!!";
        System.out.println(message.endsWith("!"));
        System.out.println(message.length());
        System.out.println(message.indexOf("w"));
        System.out.println(message.indexOf("Jerry"));
        System.out.println(message.compareTo(message_1));
        System.out.println(message_1);
        System.out.println(message);
        System.out.println(message.replace("o", "i"));
        System.out.println(message.trim()); //To remove space in the beginning or in the end of a string
        System.out.println(message);
        System.out.println(message.toLowerCase());
    }
}
