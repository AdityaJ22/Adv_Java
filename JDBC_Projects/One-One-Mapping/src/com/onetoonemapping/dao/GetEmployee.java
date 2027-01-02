package com.onetoonemapping.dao;

import org.hibernate.Session;

import com.onetoonemapping.model.Employee;
import com.onetoonemapping.util.HibernateUtil;

public class GetEmployee {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSession();
		Employee employee=session.get(Employee.class, 1);
		System.out.println(employee);
		HibernateUtil.closeConnection();
	}

}
