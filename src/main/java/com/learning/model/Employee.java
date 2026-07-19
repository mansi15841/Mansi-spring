package com.learning.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Component
public class Employee {
	private int id = 1;
	private String name = "Mansi", gender ="female";
	private int salary=50000;
	
//	@Autowired
	private Address address;
	
	public Employee() {
		System.out.println("Employee.Employee()");
	}
	
	public void setName(String name) {
		this.name = name;
		System.out.println("Employee.setName()");
	}
	
//	@Autowired
	public void setAddress(Address address) {
		this.address = address;
		System.out.println("Employee.setAddress()");
	}

	@Autowired
	public Employee(Address address) {
		this.address = address;
		System.out.println("Employee.Employee(1)");
	}
	
	public Employee(int id, String name, String gender, int salary, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.salary = salary;
		this.address = address;
	}

	
	
}

