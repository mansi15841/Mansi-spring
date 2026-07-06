package com.learning.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class Employee {
	private int id;
	private String name, gender;
	private int salary;
	
	public Employee() {
		System.out.println("object created");
	}
	
	public void setName(String name) {
		this.name = name;
		System.out.println("setter is called");
	}

	public Employee(int id, String name, String gender, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.salary = salary;
		System.out.println("All-args constructor is called");
	}
	
	
}

