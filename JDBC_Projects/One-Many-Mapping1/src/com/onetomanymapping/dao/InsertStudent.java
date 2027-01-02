package com.onetomanymapping.dao;

import java.util.Set;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.onetomanymapping.model.Branch;
import com.onetomanymapping.model.Student;
import com.onetomanymapping.util.HibernateUtil;

public class InsertStudent {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		Transaction transaction =session.beginTransaction();
		
		Branch branch = new Branch("CS");
		
		Student student1 = new Student("Test", branch);
		Student student2 = new Student("Demo", branch);
		
		session.save(student1);
		session.save(student2);
		
		transaction.commit();
		
		System.out.println("Data Added Successfully");
		
		HibernateUtil.closeConnection();
		

	}

}
