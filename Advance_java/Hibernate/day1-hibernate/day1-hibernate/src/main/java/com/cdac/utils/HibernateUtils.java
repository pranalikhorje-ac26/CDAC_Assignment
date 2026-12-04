package com.cdac.utils;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class HibernateUtils {
	private static SessionFactory factory;
	static {
		System.out.println("in static init block");
		factory=new Configuration() //creates empty config object
				.configure() //loads properties from hibernate config file
				.buildSessionFactory();//build session factory
	}
	//getter
	public static SessionFactory getFactory() {
		return factory;
	}
	

}
