package com.nativesqlquery.dao;

import org.hibernate.Session;

import com.nativesqlquery.model.Student;
import com.nativesqlquery.util.HibernateUtil;

public class LevelOneCacheGet {

	public static void main(String[] args) {
		
		Session session = HibernateUtil.getSession();
		
		try
		{
			Student student=session.get(Student.class, 4);
			System.out.println(student+" "+student.hashCode());
			
			session.evict(student);
			
			Student student1=session.get(Student.class, 4);
			System.out.println(student+" "+student1.hashCode());
			
			session.clear();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			HibernateUtil.closeConnection();
		}

	}

}
