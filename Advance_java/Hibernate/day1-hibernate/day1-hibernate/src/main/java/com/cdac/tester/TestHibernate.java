package com.cdac.tester;

import org.hibernate.SessionFactory;

import com.cdac.utils.HibernateUtils;

public class TestHibernate {

	public static void main(String[] args) {
		try (SessionFactory sf = HibernateUtils.getFactory()) {
			System.out.println("Hibernate up & running");
			
		} //JVM - sf.close() -> DBCP cleaned up -> DB connections are closed
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}
