package com.Inheritence;

class vehicle{
	void start() {
		System.out.println("Vehicle started");
	}
}

class car extends vehicle{
	void mahindr() {
		System.out.println("Mahindra brand of car");
	}
}

class Bike extends vehicle{
	void bullet() {
		System.out.println("Royal Enfield part of bike");
	}
}
public class HierarichalInheritence {
	public static void main(String[] args) {
		car c = new car();
		c.start();
		c.mahindr();
		
		Bike b = new Bike();
		b.bullet();
		b.start();
		
	}

}
