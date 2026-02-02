package com.Day1;

public class Implicittypecasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int item =10;
		double itemsdouble = item;    // implicit type casting    
		
		double priceperitem = 110;
		double total =  itemsdouble * priceperitem;
		
		System.out.println("Items : " +item);
		System.out.println("Total bill :" +total);
		
		
		
		/*defination : “Implicit typecasting in Java is the automatic conversion
		  of a smaller data type into a larger data type.
		  
		It is done by the Java compiler without any manual code.
		This usually happens when there is no data loss.
		This makes type conversion safe and easy.”  */
		

	}

}
