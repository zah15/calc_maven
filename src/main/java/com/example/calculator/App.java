package com.example.calculator;

public class App {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        int a = 10;
        int b = 3;
        System.out.println("calculator results:");
        System.out.println("New change: ");
        System.out.println(a + " + " + b + " = " + calculator.add(a, b));
        System.out.println(a + " - " + b + " = " + calculator.subtract(a, b));
        System.out.println(a + " * " + b + " = " + calculator.multiply(a, b));
        System.out.println(a + " / " + b + " = " + calculator.divide(a, b));
    }
}
