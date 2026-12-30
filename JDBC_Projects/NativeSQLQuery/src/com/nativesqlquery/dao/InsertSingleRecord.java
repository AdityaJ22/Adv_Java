package com.nativesqlquery.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

import com.nativesqlquery.model.Student;
import com.nativesqlquery.util.HibernateUtil;

public class InsertSingleRecord {

	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSession();
		Transaction transaction = null;
		
		try
		{
			if(session!=null)
			{
				transaction = session.beginTransaction();
				
				if(transaction!=null)
				{
					NativeQuery<Student>query=session.createNativeQuery("insert into student(sid,sname,sdiv,sstd) values(?,?,?,?)");
					query.setParameter(1, 1);
					query.setParameter(2, "Test");
					query.setParameter(3, "A");
					query.setParameter(4, 10);
					int count=query.executeUpdate();
					if(count>0)
					{
						transaction.commit();
						System.out.println("Data Added Successfully");
					}
					else
					{
						transaction.rollback();
						System.out.println("Something went wrong");
					}
					
				}
				else
					System.out.println("Transcation is null");
			}
			else
				System.out.println("Session is null");
			
		}catch (Exception e) {
			// TODO: handle exception
		}
		finally {
			HibernateUtil.closeConnection();
		}

	}

}
