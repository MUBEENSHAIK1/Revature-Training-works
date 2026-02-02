package com.Day2;

import java.util.Scanner;

public class Calculator {

	public void Addition() {
		int num1, num2, sum;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number :");
		num1 = sc.nextInt();
		System.out.println("Enter the second number :");
		num2 = sc.nextInt();
		
		sum = num1 + num2;
		System.out.println("Addition :"+sum);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator cal = new Calculator();
		cal.Addition();
		

	}

}
