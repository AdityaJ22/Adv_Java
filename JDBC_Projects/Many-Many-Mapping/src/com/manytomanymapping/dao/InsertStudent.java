package com.manytomanymapping.dao;

import java.util.Set;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.manytomanymapping.model.Course;
import com.manytomanymapping.model.Student;
import com.manytomanymapping.util.HibernateUtil;

public class InsertStudent {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		Transaction transaction =session.beginTransaction();
		
		
		Course course1 = new Course("Java");
		Course course2=new Course("Springboot");
		
		Set<Course>courses1 = Set.of(course1,course2);
		
			
		Course course3 = new Course("Hibernate");
		Course course4=new Course("J2EE");
		
		Set<Course>courses2 = Set.of(course3,course4);
		
		Student student1 = new Student("Test", courses2);
		Student student2 = new Student("Demo", courses2);
		
		session.save(student1);
		session.save(student2);
		
		transaction.commit();
		
		
		
		System.out.println("Data Added Successfully");
		
		HibernateUtil.closeConnection();
		

	}

}
