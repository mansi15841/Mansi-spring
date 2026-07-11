package com.learning;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Employee_lifecycle;

public class Main_lifecycle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext ioc = new ClassPathXmlApplicationContext("lifecycle.xml");
		
		Employee_lifecycle obj = ioc.getBean("emp1",Employee_lifecycle.class);
		System.out.println(obj);
		
		ioc.registerShutdownHook();
	}

}
