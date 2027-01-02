package com.manytomanymapping.dao;

import org.hibernate.Session;

import com.manytomanymapping.model.Student;
import com.manytomanymapping.util.HibernateUtil;

public class GetStudent {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		
		Student student1=session.get(Student.class, 1);
		Student student2=session.get(Student.class, 4);
		System.out.println(student1);
		System.out.println(student2);
		
		HibernateUtil.closeConnection();
	}
}
