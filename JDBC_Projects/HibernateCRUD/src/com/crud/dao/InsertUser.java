package com.crud.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.crud.model.User;

public class InsertUser {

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
			
			User user = new User(1, "Test", "test@gmail.com");
			
			Object uid=session.save(user);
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
