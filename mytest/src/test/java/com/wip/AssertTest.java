package com.wip;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class AssertTest {

	@Test
	public void testAssertion() {
		String str1 = new String("Hello");
		String str2 = new String("Hello");
		String str3 = null;
		
		String str4 = "Hello";
		String str5 = "Hello";
		
		assertEquals(str1,str2);
		assertNotEquals("hh",str2);
		assertNull(str3);
		assertNotNull(str5);
		assertSame(str4, str5);
		assertNotSame(str1, str5);
		
		int val1=66;
		int val2=33;
		
		assertTrue(val2<val1);
		assertFalse(val2>val1);
		
		String[] exepArr = {"One","Two","three"};
		String[] resultArr = {"One","Two","three"};
		
		assertArrayEquals(exepArr, resultArr);
		
	}
	
}
