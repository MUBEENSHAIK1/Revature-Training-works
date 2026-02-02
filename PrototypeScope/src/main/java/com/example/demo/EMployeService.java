package com.example.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype")
public class EMployeService {
	public EMployeService(){
		System.out.println("Employe service constructor called ");
	}
	
	public String getEmployeinfo() {
		return "Employee servoice - protypebean ";
	}

}
