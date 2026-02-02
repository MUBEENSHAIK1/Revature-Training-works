package com.Day1;

import java.util.Scanner;

public class Switch {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter age :");
	int age = sc.nextInt();
	
	switch(age) {
	case 17: 
		System.out.println("Teen age");
		break;
	case 18 :
		System.out.println("Eligible for vote ");
		break;
	case 21 :
		System.out.println("Eligible for dance");
		break;
		
	default:System.out.println("Inavalid age ");
	break;
	} 
	
	sc.close();
	
}
}


/* “Switch is a control statement used to select one option from multiple choices based on a value.”
 
 //Long defination
 “The switch statement in Java is a decision-making control statement.
It is used to execute one block of code from multiple options based on a value.
It works as an alternative to multiple if-else statements.
This makes the code cleaner and easier to read.” 
 * */
