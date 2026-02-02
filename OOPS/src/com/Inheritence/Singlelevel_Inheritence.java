package com.Inheritence;

import java.util.Scanner;

class employee{
	int id;
	String name;
	
	void work() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the id of the employee :");
		id=sc.nextInt();
		
	//	sc.nextLine();
		System.out.println("Enter the name :");
		name=sc.next();
		
		System.out.println(name +"is on duty");
		sc.close();
	}
}
class Manager extends employee{
	void approvelleave() {
		System.out.println(name+"Approval leave");
	}
}

public class Singlelevel_Inheritence {
	public static void main(String[] args) {
		Manager mg = new Manager();
		mg.work();
		mg.approvelleave();
	
}
}
