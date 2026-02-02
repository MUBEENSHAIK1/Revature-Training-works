package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PrototypeScopeApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(PrototypeScopeApplication.class, args);
		
		EMployeService obj1 = context.getBean(EMployeService.class);
		EMployeService obj2 = context.getBean(EMployeService.class);
		
		System.out.println(" Obj1 hashCode : "+obj1.hashCode());
		System.out.println(" Obj2 hashCode : "+obj2.hashCode());
		
		
		if(obj1==obj2)
		{
			System.out.println(" Same Object ");
		}
		else
		{
			System.out.println("Different Object");
		}
		}
	}


