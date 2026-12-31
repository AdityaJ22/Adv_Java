package com.leveltwocache.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.leveltwocache.model.Bike;
import com.leveltwocache.util.HibernateUtil;

public class InsertBike {

	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSession();
		Transaction transaction = null;
		
		try
		{
			if(session!=null)
			{
				transaction=session.beginTransaction();
				Bike bike = new Bike("R15","Yamaha");
				session.save(bike);
				if(transaction!=null)
				{
					transaction.commit();
					System.out.println("Data added successfully");
				}
				else
				{
					transaction.rollback();
					System.out.println("Something went wrong");
				}
				
			}
			else
				System.out.println("Sesson is null");
			
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			HibernateUtil.closeConnection();
		}
		

	}

}
