package com.nativesqlquery.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.nativesqlquery.model.Student;
import com.nativesqlquery.util.HibernateUtil;

public class LevelOneCacheInsert {

	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSession();
		Transaction transaction = session.beginTransaction();
		
		try
		{
			Student student = new Student(4,"ABC","D",7);
			session.save(student);
			transaction.commit();
			System.out.println("Data Added Successfully");
			
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			HibernateUtil.closeConnection();
			
		}
		

	}

}
