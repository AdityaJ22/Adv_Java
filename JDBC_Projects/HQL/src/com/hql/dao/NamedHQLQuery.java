package com.hql.dao;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hql.model.Employee;
import com.hql.util.HibernateUtil;

public class NamedHQLQuery {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		
		try {
			Query<Object[]> query=session.getNamedNativeQuery("select_employee");
			query.setParameter("id", 1);
			List<Object[]> list=query.getResultList();
			
			list.forEach(row->{
				for(Object obj:row)
				{
					System.out.println(obj);
					System.out.println();
				}
			});
			
			
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			HibernateUtil.closeConnection();
		}

	}

}
