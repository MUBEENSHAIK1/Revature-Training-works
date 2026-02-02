package com.Day1;

import java.util.Scanner;
public class Primitive_userinputdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the experinece :");
		byte experince = sc.nextByte();
		
	//	System.out.println("Enter employeename :");
	//   String name = sc.next();
		
		System.out.println("Enter the emp id :");
		short empid = sc.nextShort();
		
		System.out.println("Enter empid :");
		int id = sc.nextInt();
		
		System.out.println("Enter Acoount number :");
		long AccntNumber = sc.nextLong();
		
		System.out.println("Enter the dicount percentage :");
		float perctge = sc.nextFloat();
		
		System.out.println("Enter the salary :");
		double salary = sc.nextDouble();
		
		System.out.println("Enter the grade (O,A,B,C,D)");
		char grade = sc.next().charAt(0);
		
		System.out.println("Enter the status of employe :");
		boolean ispermanent =sc.nextBoolean();
		
		System.out.println("\n -------Employee details ---------");
		
		System.out.println("Experience :"+experince);
		System.out.println("branchcode :" +empid);
		System.out.println("Employee id :" +empid);
		System.out.println("Account number :" +AccntNumber);
		System.out.println("Attendece % :" +perctge);
		System.out.println("salary :"+salary);
		System.out.println("Grade :"+grade);
		System.out.println("Permanent Employee :" +ispermanent);
		
		sc.close();
		
		
		

	}

}

