package com.nativesqlquery.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;

import com.nativesqlquery.model.Student;
import com.nativesqlquery.util.HibernateUtil;

public class InsertMultiRecords {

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
					String insertQuery="""
							insert into Student VALUES(2,'Demo','B',9),(3,'Sample','C',8)
							""" ;
					NativeQuery<Student>query=session.createNativeQuery(insertQuery);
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
