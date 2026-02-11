package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	
	
}











/* Why second?

Because:


******Repository works only on Entity***

It talks directly to the database

What you write here:

extends JpaRepository<Employee, Long>

*No business logic

*No HTTP code



“Repository is like a data clerk. It only saves and fetches data.”*/