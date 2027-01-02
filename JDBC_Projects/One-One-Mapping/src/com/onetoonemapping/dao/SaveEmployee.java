package com.onetoonemapping.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.onetoonemapping.model.Account;
import com.onetoonemapping.model.Employee;
import com.onetoonemapping.util.HibernateUtil;

public class SaveEmployee {

	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSession();
		Transaction transaction = session.beginTransaction();
		
		try
		{
			Account account = new Account("Test", "Saving");
			Employee employee = new Employee("Test", 10000.0, account);
			
			session.save(employee);
			
			transaction.commit();
			
			System.out.println("Data added successfully");
			
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			HibernateUtil.closeConnection();
		}

	}

}
