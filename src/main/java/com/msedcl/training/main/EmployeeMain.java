package com.msedcl.training.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.training.main.config.AppConfig;
import com.msedcl.training.main.repository.EmployeeRepositoryImpl;

public class EmployeeMain {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);
		EmployeeRepositoryImpl employeeRepositoryImpl= applicationContext.getBean(EmployeeRepositoryImpl.class);
//		employeeRepositoryImpl.saveEmployee("SHAILESH", 20000);
//		employeeRepositoryImpl.saveEmployee("SHALMALI", 30000);
//		employeeRepositoryImpl.saveEmployee("GAURI", 26000);
//		employeeRepositoryImpl.saveEmployee("PRASAD", 28000);
		
		int count = employeeRepositoryImpl.getEmployeeCount();
		System.out.println("COUNT OF EMPLOYEES ::"+count);
		
		
		applicationContext.close();

	}

}
