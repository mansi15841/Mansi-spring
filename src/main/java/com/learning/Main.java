package com.learning;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.learning.dao.EmployeeDao;
import com.learning.model.Employee;

public class Main {
	
	public static void main(String args[]) {
		ApplicationContext ioc = new ClassPathXmlApplicationContext("application-context.xml");
		
		EmployeeDao edao = ioc.getBean("edao",EmployeeDao.class);
		Employee emp = new Employee(2,"Mansi","female",50000);
		
//		edao.saveEmployee(emp);
		
//		edao.DeleteEmployee(3);
		
		edao.UpdateEmployee(emp);
		
		List<Employee> allEmp = edao.getallEmp();
		System.out.println(allEmp);
	}
}
