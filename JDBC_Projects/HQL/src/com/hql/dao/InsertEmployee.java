package com.hql.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


import com.hql.model.Employee;

public class InsertEmployee {
	
	public static void main(String[] args) {
		SessionFactory factory=null;
		Session session = null;
		Transaction transaction = null;
		
		try
		{
			
			Configuration configuration = new Configuration();
			configuration.configure();
			
			factory = configuration.buildSessionFactory();
			
			session = factory.openSession();
			
			transaction = session.beginTransaction();
			
			Employee employee = new Employee();
			employee.setEmpname("Test");
			employee.setEmpsalary(10000.00);
			
			Object uid=session.save(employee);
			//session.persist(user);
			
			transaction.commit();
			
			System.out.println("Data Inserted Successfully "+uid);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			factory.close();
			session.close();
		}

	}

}
