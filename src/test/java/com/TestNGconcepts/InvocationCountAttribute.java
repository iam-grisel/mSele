package com.TestNGconcepts;

import org.testng.annotations.Test;

public class InvocationCountAttribute {
	
	@Test(invocationCount = 5)
	public void testAA() {
		System.out.println("This is testAA.");
	}

}
