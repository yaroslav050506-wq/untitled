package org.example;

import java.util.Scanner;

public class Ageverify {
    public static void main(String[] args){


    }
    public static String user_age(int age) {
        if (age <= 18) {
            return ("Молодой");
        } else if (age >= 65) {
            return ("Старый");
        } else {
            return ("Зрелый");
        }
    }

}

