package com.example;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Calculator demo:");
        System.out.println("2 + 3 = " + calc.add(2, 3));
        System.out.println("5 - 1 = " + calc.sub(5, 1));
        System.out.println("4 * 2 = " + calc.mul(4, 2));
        System.out.println("8 / 4 = " + calc.div(8, 4));
        try{
            System.out.println("1 / 0 = ?");
            System.out.println(calc.div(1, 0));
        }catch(ArithmeticException ex){
            System.out.println("OOPS! "+ex.getMessage());
        }

    }
}