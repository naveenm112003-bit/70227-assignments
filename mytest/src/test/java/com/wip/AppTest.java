package com.wip;

import static org.junit.Assert.assertEquals;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class AppTest {
	App app;
	
	@BeforeClass
	public static void setUpClass() {
		
		System.out.println("From setUpClass()");
	}
	
	@Before
	public void setUp() {
		app = new App();
		System.out.println("From setUp()");
	}
	
	@Test
	public void testAdd() {
		System.out.println("From testAdd()");
		assertEquals(12, app.add(11,1));
	}
	@Test
	public void testAddNegative() {
		System.out.println("From testAddNegative()");
		assertEquals(10, app.add(11,-1));
	}
	
	@Test
	public void testMultiply() {
		System.out.println("From testMultiply()");
		assertEquals(12, app.multiply(12,1));
	}

	@Test(expected = ArithmeticException.class)
	public void testDivide() {
		System.out.println("From testDivide()");
		assertEquals(1, app.divide(1,0));
	}
	
	@After
	public void tearDown() {
		app = null;
		System.out.println("From tearDown()");
	}
	
	@AfterClass
	public static void tearDownClass() {
		
		System.out.println("From tearDownClass()");
	}


}
