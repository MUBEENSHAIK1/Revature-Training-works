package com.Day5.CollectionsDemo;
import java.util.*;
class Students {
	String name;
	int age;
	
	Students(String na, int ag) {
		name = na;
		age = ag;
	}
	
	public String toString() {
		return "Name :"+name + "Age :"+age;
		
	}
}
public class LinkedListDemo {
    public static void main(String[] args) {
		LinkedList<String> animals = new LinkedList<>();
		animals.add("Dog");
		animals.add("Cat");
		animals.add("Horse");
		animals.add("fox");
		System.out.println("Linkedlist :"+animals);
		
		String str = animals.get(1);
		System.out.println("Element at 1 :"+str);
		
		Iterator<String> itr = animals.iterator();
		while (itr.hasNext()) {
			
			System.out.println(itr.next());
		}
		
		
	}
}
