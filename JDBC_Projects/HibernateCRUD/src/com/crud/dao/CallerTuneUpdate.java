package com.crud.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.crud.model.CallerTune;
import com.crud.model.User;
import com.crud.util.HibernateUtil;

public class CallerTuneUpdate {

	public static void main(String[] args) {
		Transaction transaction=null;
		try
		{
			Session session = HibernateUtil.getSession();
			if(session!=null)
			{
				transaction =  session.beginTransaction();
				CallerTune tune = session.get(CallerTune.class, 3);
				tune.setcName("CallerTune3");
				session.saveOrUpdate(tune);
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
