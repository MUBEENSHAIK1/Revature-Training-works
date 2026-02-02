package com.Day2;

public class Methoddemo1 {
    public int max(int num1 , int num2) {
  	  if(num1>num2)
  		  return num1;
  	  else
  		  return num2;
    }
    
	public static void main(String[] args) {
		Methoddemo1 md = new Methoddemo1();
		int maxvalue = md.max(15000, 40000);
		System.out.println("Max value :"+maxvalue);
		
		
//		Calculator cal = new Calculator();
//		cal.Difference(200,60);

	}

}



//Method signature :“A method signature consists of the method name and parameters in Java.”

/* Method :A method in Java is a block of code that performs a specific task.
It is defined inside a class and can be called when needed.
Methods help reuse code and improve readability.
This makes programs easier to maintain.”

🔹 One-Line Version :

“A method is a function in Java used to perform a specific task.”   */
