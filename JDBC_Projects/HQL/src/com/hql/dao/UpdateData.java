package com.hql.dao;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hql.util.HibernateUtil;

public class UpdateData {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		Transaction transaction=null;
		
		
		try
		{
			if(session!=null)
				transaction= session.beginTransaction();
			else
				System.out.println("Session is null");
			
			if(transaction!=null)
			{
				
				int count=0;
				Query query=session.createQuery("UPDATE com.hql.model.Employee SET empname=:name WHERE empid=:id");
				query.setParameter("name", "Demo");
				query.setParameter("id", 2);
				count=query.executeUpdate();
				if(count>0)
				{
					transaction.commit();
					System.out.println("Data Updated Successfully");
					
				}
				else
				{
					transaction.rollback();
					System.out.println("Something went wrong");
				}
			}
			else
				System.out.println("Transaction is null");
			
		}catch (Exception e) {
			System.out.println(e.getStackTrace());
		}
		finally {
			HibernateUtil.closeConnection();
		}

	}

}
