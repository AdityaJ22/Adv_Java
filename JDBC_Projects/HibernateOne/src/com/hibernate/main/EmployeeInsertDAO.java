package com.hibernate.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.model.Employee;

public class EmployeeInsertDAO {

	public static void main(String[] args) {

		//step1: load Config-config file
		Configuration configuration = new Configuration().configure();
		
		//step2:create SessionFactory
		SessionFactory factory = configuration.buildSessionFactory();
		
		//step3: get Session
		Session session = factory.openSession();
		
		//step 4: create Transcation
		Transaction transaction =session.beginTransaction();
		
		Employee employee = new Employee(1,"Test");
		
		//step 5:save object
		session.save(employee);
		
		//step 6:commit
		transaction.commit();
		
		System.out.println("Data Saved Successfully");
		
		//step 7:close session
		factory.close();
		session.close();

	}

}
