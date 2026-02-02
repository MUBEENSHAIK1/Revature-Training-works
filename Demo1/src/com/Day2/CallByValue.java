package com.Day2;

public class CallByValue {

    public static void main(String[] args) {

        String name1 = "Mubeen";
        String name2 = "Saikumar";

        System.out.println("Before calling swap:");
        System.out.println("name1 = " + name1);
        System.out.println("name2 = " + name2);

        swap(name1, name2);

        System.out.println("\nAfter calling swap:");
        System.out.println("name1 = " + name1);
        System.out.println("name2 = " + name2);
    }

    static void swap(String name1, String name2) {

        System.out.println("\nInside swap before swapping:");
        System.out.println("name1 = " + name1);
        System.out.println("name2 = " + name2);

        String temp = name1;
        name1 = name2;
        name2 = temp;

        System.out.println("\nInside swap after swapping:");
        System.out.println("name1 = " + name1);
        System.out.println("name2 = " + name2);
    }
}
/*“Call by value in Java means a copy of the variable’s value is passed to a method.
Any changes made inside the method do not affect the original variable.
Java always uses call by value for method calls.
This ensures the original data remains safe.” */

