package com.codewithmosh.escape_sequence;

public class Main {
    public static void main(String[] args) {
        String messsage = "Hello  \"Henry!\"";

        
        System.out.println(messsage);
        // c:\Windows\...
        String message = "c:\\Windows\\...";
        System.out.println(message);
        // c:\Windows\... \n
        message = "c:\nWindows\\...";
        System.out.println(message);

        // c:\Windows\... \t
        message = "c:\tWindows\\...";
        System.out.println(message);
    }
}
