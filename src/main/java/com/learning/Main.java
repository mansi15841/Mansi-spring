package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.learning.model.Address;
import com.learning.model.Employee;

public class Main {
	
	public static void main(String args[]) {
		ApplicationContext ioc = new AnnotationConfigApplicationContext("com.learning.model");
		
		System.out.println("---------------------------------");
		
		Employee bean = ioc.getBean("employee",Employee.class);
		
		System.out.println(bean);
		
		System.out.println("---------------------------------");
		
		Address bean2 = ioc.getBean(Address.class);
		
		System.out.println(bean2);
		
	}
}
