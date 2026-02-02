package com.Day1;

import java.util.Scanner;

public class Controllstatement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the salary :");
		int salary = sc.nextInt();
		
		if(salary >=90) {
			System.out.println("yours best salary");
		} else if (salary >=80 && salary<90) {
			System.out.println("good salary");
		} else {
			System.out.println("very less salary");
		}
		sc.close();
	}
}


/* Controll statement : “Control statements control the flow of execution in a Java program.”
 * 🔹 Types of Control Statements ()

Decision-making – if, if-else, switch

Looping – for, while, do-while

Jumping – break, continue, return
  
  */
 