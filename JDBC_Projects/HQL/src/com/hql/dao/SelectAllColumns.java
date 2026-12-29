package com.hql.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hql.model.Employee;
import com.hql.util.HibernateUtil;

public class SelectAllColumns {

	public static void main(String[] args) {
		
		
Session session = HibernateUtil.getSession();
		
		try
		{
			Query<Employee> query=session.createQuery("FROM com.hql.model.Employee WHERE empname=:name");
			query.setParameter("name", "Test");
			List<Employee>list=query.getResultList();
			
			list.forEach(row->{
				System.out.println(row);
			});
		}catch (Exception e) {
			System.out.println(e.getStackTrace());
		}
		finally {
			HibernateUtil.closeConnection();
		}


	}

}
