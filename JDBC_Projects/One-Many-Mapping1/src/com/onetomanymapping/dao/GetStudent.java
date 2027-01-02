package com.onetomanymapping.dao;

import org.hibernate.Session;

import com.onetomanymapping.model.Student;
import com.onetomanymapping.util.HibernateUtil;

public class GetStudent {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		
		Student student1=session.get(Student.class, 1);
		Student student2=session.get(Student.class, 2);
		System.out.println(student1);
		System.out.println(student2);
		
		HibernateUtil.closeConnection();
	}
}
