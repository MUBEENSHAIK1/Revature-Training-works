package com.Assignments;

import java.util.Scanner;

public class Assignment1 {
public static void main(String[] args) {
	
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter student ID :");
	int studentId = sc.nextInt();
	
	System.out.println("Enter Student name :");
	String stdname = sc.next();
	
	System.out.println("Marks obtained from 0 to 100 :");
	int marks =sc.nextInt();
	
	System.out.println("Did student Pass (true/false)");
	boolean passed = sc.nextBoolean();
	
	System.out.println("Enter fee paid Status(true/false) :");
	boolean feeStatus = sc.nextBoolean();
	
	//PART 1
	
	if(marks >=40) {
		System.out.println("Student is passed");
	}else {
		System.out.println("Student Failed");
	}
	
	String grade;
	if(marks >= 85) {
		grade = "A";
		System.out.println("Grade : A");
	}else if (marks >=70  && marks <= 84) {
		grade ="B";
		System.out.println("Grade : B");
	}else if (marks >=50 && marks <=69) {
		grade = "C";
		System.out.println("Grade : C");
	} else {
		grade = "D";
		System.out.println("Grade : D");
	}
	
	System.out.println("Student ID :" +studentId +" Name : " +stdname);
	System.out.println("Student Marks :" +marks);
	System.out.println("Student Grade :"+grade);
	System.out.println("Student fee paid status :"+feeStatus);
	
	System.out.println("He/she Eligible for Certificate :");
	if (passed && feeStatus) {
		System.out.println("Eligible for Certificate");
		
	}else {
		System.out.println("Not eligible for certificate");
	}
	sc.close();
	
    System.out.println("Allocated Course :");
	switch(grade) {
	case "A" :
		System.out.println("Data Science");
		break;
	case "B" :
		System.out.println("JavaFull Stack");
		break;
	case "C" :
		System.out.println("Web development");
		break;
	case "D" :
		System.out.println("Basic Programming");
		break;
	default : System.out.println("Counseling");
	break;
	}
	sc.close();
}
}

