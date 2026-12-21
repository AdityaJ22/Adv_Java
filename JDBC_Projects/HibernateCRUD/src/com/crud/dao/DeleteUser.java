package com.crud.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.crud.model.User;
import com.crud.util.HibernateUtil;

public class DeleteUser {

	public static void main(String[] args) {
		Session session = null;
		Transaction transaction = null;
		
		try {
			session = HibernateUtil.getSession();
			if(session!=null)
			{
				transaction = session.beginTransaction();
				User user=session.get(User.class,1);
				if(user!=null)
				{
					session.delete(user);
					transaction.commit();
					System.out.println("Deleted Successfully");
				}
				else
				{
					System.out.println("Data Not Found");
				}
				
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
