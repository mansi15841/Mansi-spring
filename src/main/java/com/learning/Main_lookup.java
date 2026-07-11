package com.learning;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.model.Address;
import com.learning.model.Employee;
import com.learning.model.Employee_abstract;

public class Main_lookup {
	
	public static void main(String args[]) {
		ApplicationContext ioc = new ClassPathXmlApplicationContext("look-up.xml");
		
		Employee_abstract bean = ioc.getBean("emp1",Employee_abstract.class);
		System.out.println(bean);
		
		bean.setAddress(bean.applyAddress());
		System.out.println(bean);
		
		Address a1 = bean.applyAddress();
		System.out.println(a1);
		

	}
}
