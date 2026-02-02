package com.Day1;

public class ExplicitTypeconversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
/* Explicit type conversion in Java is the manual conversion of a larger data type into a smaller data type.
It is done by the programmer using a cast operator.
This is required when there is a possibility of data loss.
This gives the programmer control over type conversion.”

//Short Answer
“Explicit type conversion is the manual conversion of a larger data type to a smaller data type using casting in Java.”
*/
		
		
		double distancekm = 12.89;
		int displaykm = (int)distancekm;
		
		System.out.println("Actual distance :" + distancekm);
		System.out.println("Display km :" + displaykm);
		System.out.println("-------------------------");
		
		char grade = 'E';
		int gradeCode = (int) grade;
		
		char backtochar = (char) gradeCode;
		
		System.out.println("Grade :" +grade);
		System.out.println("grade :" +gradeCode);
		System.out.println("Back to cahr  :" +backtochar);

	}

}
