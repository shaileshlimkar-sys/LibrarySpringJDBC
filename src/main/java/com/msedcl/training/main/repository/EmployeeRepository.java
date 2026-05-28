package com.msedcl.training.main.repository;

import java.util.List;

import com.msedcl.training.main.entity.Employee;

public interface EmployeeRepository {
	public void saveEmployee(String name, double salary);
	public int getEmployeeCount();
	public List<Employee> getAllEmployees();
}
