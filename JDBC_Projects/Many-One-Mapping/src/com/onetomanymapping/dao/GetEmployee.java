package com.onetomanymapping.dao;

import org.hibernate.Session;

import com.onetomanymapping.model.Department;
import com.onetomanymapping.util.HibernateUtil;

public class GetEmployee {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		
		Department department=session.get(Department.class, 1);
		
		System.out.println(department);
		
		HibernateUtil.closeConnection();
	}
}
