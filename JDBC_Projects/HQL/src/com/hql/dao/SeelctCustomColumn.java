package com.hql.dao;

import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hql.model.Employee;
import com.hql.util.HibernateUtil;


public class SeelctCustomColumn {

	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSession();
		
		try
		{
			Query<Employee>query=session.createQuery("SELECT empname FROM com.hql.model.Employee WHERE empid=:id");
			query.setParameter("id", 1);
			Optional<Employee>optional=query.uniqueResultOptional();
			
			if(optional.isPresent())
			{
				
				//Object[] obj=optional.get();
				System.out.println(optional.get());
			}
			else
			{
				System.out.println("Data Not Found");
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			HibernateUtil.closeConnection();
		}

	}

}
