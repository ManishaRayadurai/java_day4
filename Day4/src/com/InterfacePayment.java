package com;

interface Payment {
    void makePayment(double amount);
}

class UPIPayment implements Payment {

    @Override
    public void makePayment(double amount) {
        System.out.println("Payment of " + amount + " completed using UPI");
    }
}

class CardPayment implements Payment {

    @Override
    public void makePayment(double amount) {
        System.out.println("Payment of " + amount + " completed using Card");
    }
}

public class InterfacePayment {

    public static void main(String[] args) {

        Payment p1 = new UPIPayment();
        Payment p2 = new CardPayment();

        p1.makePayment(1500);
        p2.makePayment(2500);
    }
}