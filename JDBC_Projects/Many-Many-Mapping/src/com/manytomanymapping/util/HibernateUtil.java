package com.manytomanymapping.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	
	 static Configuration configuration = null;
	 static SessionFactory sessionFactory=null;
	 static Session session = null;
	
	static {
		try
		{
			configuration = new Configuration();
			configuration.configure();
			sessionFactory = configuration.buildSessionFactory();
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	public static Session getSession()
	{
		if(sessionFactory!=null)
		{
			session = sessionFactory.openSession();
			
		}
		return session;
	}
	public static void closeConnection()
	{
		sessionFactory.close();
		session.close();
	}
	
}
