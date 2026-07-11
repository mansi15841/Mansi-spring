package com.learning.model;

abstract public class Employee_abstract {
	private String name;
	int age, salary;	
	
	Address address;
	
	public abstract Address applyAddress();

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee_abstract [name=" + name + ", age=" + age + ", salary=" + salary + ", address=" + address + "]";
	}

	
	
	
}

