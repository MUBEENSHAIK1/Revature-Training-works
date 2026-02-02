package com.Day1;


public class Loop {
 public static void main(String[] args) {
	
	 for(int num =1; num <=5; num++) {
		 System.out.println(num);
	 }
	 System.out.println("--------------------------------");
	 String empnames[] = {"Ajay" , "Mubeen" ,"Rohit"};
	 for(String empname :empnames) {
		 System.out.println(empname);
	 }
	 System.out.println("---------------------------------");
	 for(int i=0; i<empnames.length;i++) {
		 System.out.println(empnames[i]);
	 }
	 System.out.println("------------------------------------");
	 //While loop
	 
	 
	 int num =10;
	 
	 while(num <=20) {
		 System.out.println(num);
		 num++;
	 }
 
	 System.out.println("------------------------------");
	 //dowhile
	 
	 int num1 =29;
	 do {
	 System.out.println(num1);
	 num1++;
	 }while(num1<=30);
	 }
}
