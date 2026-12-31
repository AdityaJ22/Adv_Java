package com.leveltwocache.dao;

import org.hibernate.LockMode;
import org.hibernate.Session;

import com.leveltwocache.model.Bike;
import com.leveltwocache.util.HibernateUtil;

public class GetBikeDara {

	public static void main(String[] args) {
		Session session =HibernateUtil.getSession();
		
		try
		{
			Bike bike=session.get(Bike.class, 3,LockMode.READ);
			System.out.println("bike from L1: "+bike+" hashcode:"+bike.hashCode());
			session.evict(bike);
			System.out.println("bike from L2: "+bike+" hashcode:"+bike.hashCode());
			session.clear();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			HibernateUtil.closeConnection();
		}

	}

}
