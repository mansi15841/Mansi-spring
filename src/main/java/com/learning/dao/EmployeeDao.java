package com.learning.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.learning.model.Employee;
import com.learning.model.EmployeeMapper;

public class EmployeeDao {
	private JdbcTemplate jdbcTemplate;

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<Employee> getallEmp(){
		return jdbcTemplate.query("select * from employee", new EmployeeMapper());
	}
	
	public int saveEmployee (Employee e) {
		String query = "insert into employee (id,name,gender,salary) values ('"+e.getId()+"','"+e.getName()+"','"+e.getGender()+"','"+e.getSalary()+"')";
		System.out.println(query);
		return jdbcTemplate.update(query);
	}
	
	public int UpdateEmployee (Employee e) {
		String query = "update employee set name='" + e.getName() + "',salary='" + e.getSalary() + "' where id='"
				+ e.getId() + "' ";
		System.out.println(query);
		return jdbcTemplate.update(query);
	}
	
	public int DeleteEmployee(int id) {
		String query = "delete from employee where id='"+id+"'";
		System.out.println(query);
		return jdbcTemplate.update(query);
	}
}
