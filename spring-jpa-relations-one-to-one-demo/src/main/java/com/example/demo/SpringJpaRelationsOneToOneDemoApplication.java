package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringJpaRelationsOneToOneDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringJpaRelationsOneToOneDemoApplication.class, args);
	}

}


/* Flow happens like this:

1️⃣ Controller

Receives request (DTO)

2️⃣ Service

Converts DTO → Entity

Sets One-to-One mapping

3️⃣ Repository

Saves Employee

Saves EmployeeProfile

4️⃣ Database

Stores data in two tables with relation

5️⃣ Response

Comes back to Controller

Sent to client*/
