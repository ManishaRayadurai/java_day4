package com;

import java.util.Scanner;

class InvalidAge extends Exception {

    public InvalidAge(String message) {
        super(message);
    }
}

public class ValidAge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        try {
            if (age < 18) {
                throw new InvalidAge("Age should be 18 and above");
            }

            System.out.println("Eligible for registration");

        } catch (InvalidAge e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Success");
            sc.close();
        }
    }
}