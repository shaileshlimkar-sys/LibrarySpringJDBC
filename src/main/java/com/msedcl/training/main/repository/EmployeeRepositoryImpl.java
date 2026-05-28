package com.msedcl.training.main.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.msedcl.training.main.entity.Employee;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {
	
	JdbcTemplate jdbcTemplate;
	private final String INSERT_INTO_QUERY= "INSERT INTO employees (name, salary) VALUES (?,?)";
	private final String SELECT_COUNT_QUERY = "SELECT COUNT(*) from employees";
	private final String SELECT_ALL_QUERY = "SELECT * from employees";
	@Override
	public void saveEmployee(String name, double salary) {
		int rowsAffected =jdbcTemplate.update(INSERT_INTO_QUERY, name,salary);
		System.out.println("EMPLOYEE inserted" +rowsAffected);
	}

	@Override
	public int getEmployeeCount() {
		int numberOfRecords= jdbcTemplate.queryForObject(SELECT_COUNT_QUERY, Integer.class);
		return numberOfRecords;
	}

	public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate) {
		super();
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		List<Employee> allEmployees= 
				jdbcTemplate.query(SELECT_ALL_QUERY, (rs,rowCount)-> new Employee(rs.getInt(1),rs.getString(2),rs.getDouble(3)));
		return allEmployees;
	}
	

}
