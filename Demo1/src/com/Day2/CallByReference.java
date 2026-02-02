package com.Day2;

public class CallByReference {

    public static void main(String[] args) {

        Ref name1 = new Ref("Test");
        Ref name2 = new Ref("Sample");

        System.out.println("In main before calling swap");
        System.out.println("name1 = " + name1.value);
        System.out.println("name2 = " + name2.value);

        swap(name1, name2);

        System.out.println("\nIn main after calling swap");
        System.out.println("name1 = " + name1.value);
        System.out.println("name2 = " + name2.value);
    }

    // Swap method
    public static void swap(Ref name1, Ref name2) {

        System.out.println("\nIn swap before swapping");
        System.out.println("name1 = " + name1.value);
        System.out.println("name2 = " + name2.value);

        String temp = name1.value;
        name1.value = name2.value;
        name2.value = temp;

        System.out.println("\nIn swap after swapping");
        System.out.println("name1 = " + name1.value);
        System.out.println("name2 = " + name2.value);
    }

    // Reference class
    static class Ref {
        String value;

        Ref(String value) {
            this.value = value;
        }
    }
}


/* “Call by reference means passing the actual reference of an object to a method.
Changes made inside the method affect the original object.
Java does not support true call by reference.
Instead, Java passes object references by value.”*/
