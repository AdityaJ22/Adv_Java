package com.onetomanymapping.dao;

import java.util.Set;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.onetomanymapping.model.Department;
import com.onetomanymapping.model.Employee;
import com.onetomanymapping.util.HibernateUtil;

public class InsertEmployee {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		Transaction transaction =session.beginTransaction();
		
		Employee employee1 = new Employee("Test",10000.0);
		Employee employee2 = new Employee("Demo",15000.0);
		
		Set<Employee>employees = Set.of(employee1,employee2);
		
		Department department = new Department();
		department.setDeptname("IT");
		department.setEmployees(employees);
		
		session.save(department);
		
		transaction.commit();
		
		System.out.println("Data Added Successfully");
		
		HibernateUtil.closeConnection();
		

	}

}
