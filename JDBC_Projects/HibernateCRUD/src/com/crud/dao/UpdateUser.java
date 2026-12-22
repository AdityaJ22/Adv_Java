package com.crud.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.crud.model.User;
import com.crud.util.HibernateUtil;

public class UpdateUser {

	public static void main(String[] args) {
		
		Transaction transaction=null;
		try
		{
			Session session = HibernateUtil.getSession();
			if(session!=null)
			{
				transaction =  session.beginTransaction();
				User user = new User(5,"Test","test02@gmail.com");
				session.saveOrUpdate(user);
				//session.update(user);
				transaction.commit();
				System.out.println("Data Updated Successfully");
			}
			else
				System.out.println("Session is null");
			
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			HibernateUtil.closeConnection();
		}

	}

}
