package com.cdac.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class TestHibernateUtils {
	private static SessionFactory sf;

	@BeforeAll //to declare a static method which gets called only once before any of the test case is called
	static void setUpBeforeClass() throws Exception {
		//get SF
		sf=HibernateUtils.getFactory();
	}

	@AfterAll //after all of the test cases are called
	static void tearDownAfterClass() throws Exception {
		sf.close();//DBCP will be closed
	}

	@Test //to declare a test case
	void testHibernateBooting() {
		assertNotNull(sf);
	}

}
