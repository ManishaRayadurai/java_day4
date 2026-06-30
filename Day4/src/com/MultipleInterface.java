package com;
interface Printable {
    void print();
}

interface Scannable {
    void scan();
}
class PrinterMachine implements Printable, Scannable {
    public void print() {
        System.out.println("Printing the document...");
    }
    public void scan() {
        System.out.println("Scanning the document...");
    }
}
public class MultipleInterface {
    public static void main(String[] args) {

        PrinterMachine pm = new PrinterMachine();

        pm.print();
        pm.scan();
    }
}
