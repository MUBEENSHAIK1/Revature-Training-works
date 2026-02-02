package com.Day4;

public class Errorhandling {
	
	public static void main(String[] args) {
		
		//Arthemetic exception
		
		try {
			int totalsalary = 50000;
			int employees = 0;
			
			int avg = totalsalary/employees;
			System.out.println("average salary :"+avg);
		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by zero 0  Arithmetic exception");
		}
		
		//NullpointException
		
		try {
			String name= null;
			System.out.println(name.length());
		} catch (NullPointerException e) {
			System.out.println("cannot find the lenght name is Null");
		}
		
		//ArrayIndexoutofBoundException
		
		try {
			String[] products = { "Pen" , "Book" , "Laptop"};
			System.out.println(products[7]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid product");
		}
	
		//NumberFormatexception
		
		try {
			String age = "Text";
			int ageN = Integer.parseInt(age);
			System.out.println("Age :"+age);
		} catch (NumberFormatException e) {
			System.out.println("error enter age numbers only");
		}
	
	
	}

}
