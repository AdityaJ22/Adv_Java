package com.hql.dao;



import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hql.util.HibernateUtil;

public class SelectMulColumns {

	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSession();
		
		try
		{
			Query<Object[]> query=session.createQuery("SELECT empname,empsalary FROM com.hql.model.Employee WHERE empname=:name");
			query.setParameter("name", "Test");
			List<Object[]>list=query.getResultList();
			
			list.forEach(row->{
				for(Object obj:row)
				{
					System.out.println(obj);
					System.out.println();
				}
			});
		}catch (Exception e) {
			System.out.println(e.getStackTrace());
		}
		finally {
			HibernateUtil.closeConnection();
		}

	}

}
