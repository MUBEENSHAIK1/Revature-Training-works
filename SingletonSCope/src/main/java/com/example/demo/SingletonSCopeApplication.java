package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SingletonSCopeApplication {

	public static void main(String[] args) {
	ApplicationContext context =	SpringApplication.run(SingletonSCopeApplication.class, args);
	
	MessageService obj1 = context.getBean(MessageService.class);
	MessageService obj2 = context.getBean(MessageService.class);
	
	System.out.println("obj1.hashcode : "+obj1.hashCode());
	System.out.println("obj2.hashcode : "+obj2.hashCode());
	
	if(obj1==obj2) {
		System.out.println("Same object singleton scope confirmed");
	} else {
		System.out.println("Different objet => Not singleton Scope");
	}
	
	
	}

}
