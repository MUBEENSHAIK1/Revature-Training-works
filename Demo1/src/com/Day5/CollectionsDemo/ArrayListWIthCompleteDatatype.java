package com.Day5.CollectionsDemo;
import java.util.*;

class Customer {
	String name;
	int balance;
	int id;
	
	//constructor
	Customer(String s, int i, int j){
		name = s;
		balance = i;
		id = j;
	}
	
	public String toString() {
		return "id :"+id +"| Name :"+name +"| Balance :"+balance;
	}
}


public class ArrayListWIthCompleteDatatype {
	

	public static void main(String[] args) {
		
		ArrayList<Customer> customerList = new ArrayList<Customer>();
		//creating
		Customer customer1 = new Customer("Mubeen", 1000, 1);
		Customer customer2 = new Customer ("Shane", 7000, 3);
		Customer customer3 = new Customer ("Ricky", 5000, 1);
		Customer customer4 = new Customer ("Tom", 3000, 6);
		Customer customer5 = new Customer ("Mick", 6000, 4);
		
		//storing
		customerList.add(customer1);
		customerList.add (customer2);
		customerList.add (customer3);
		customerList.add (customer4);
		customerList.add (customer5);
		
		for (Customer c:customerList)
			System.out.println(c);
	}

}
