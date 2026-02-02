package com.example.demo;

import org.springframework.stereotype.Service;
@Service
public class MessageService {
	public  MessageService(){
		System.out.println("MessageService constructor called : Bean created");
	}
	public String getMessage() {
		return "Hello from Message class : Singleton Bean";
	}
	

}
