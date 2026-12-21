package com.crud.dao;

import org.hibernate.Session;


import com.crud.model.User;
import com.crud.util.HibernateUtil;

public class SelectUser {

	public static void main(String[] args) {
		Session session = null;

		
		try {
			session = HibernateUtil.getSession();
			if(session!=null)
			{
				
				User user=session.get(User.class,2);//egarly loading
				//session.load(User.class, 1); //lazy loading
				System.out.println(user);
			}
			else
			{
				System.out.println("Session is null");
			}
			
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			HibernateUtil.closeConnection();
		
		}

	}

}
