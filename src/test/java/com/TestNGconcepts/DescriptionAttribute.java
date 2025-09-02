package com.TestNGconcepts;

import org.testng.annotations.Test;

public class DescriptionAttribute {
	
	@Test(description = "This is the description of the test case method AA")
	public void testAA() {
		System.out.println("This is testAA.");
	}
	
	@Test(description = "This is the description of the test case method BB")
	public void testBB() {
		System.out.println("This is testBB");
	}

}
