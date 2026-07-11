package com.learning.model;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Employee_lifecycle implements InitializingBean, DisposableBean {
	private int id;
	private String name, gender;
	private int salary;
	
	private Address address;
	
	

	@Override
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Employee.destroy()");
		
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Employee.afterPropertiesSet()");
		
	}
	
	public void xmlinitmethod() {
		System.out.println("Employee.xmlinit()");
	}
	
	public void xmldestroy() {
		System.out.println("Employee.xmldestroy()");
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
		System.out.println("Employee.setId()");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
		System.out.println("Employee.setName()");
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
		System.out.println("Employee.setGender()");
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
		System.out.println("Employee.setSalary()");
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
		System.out.println("Employee.setAddress()");
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", salary=" + salary + ", address="
				+ address + "]";
	}
	
	
	
}

