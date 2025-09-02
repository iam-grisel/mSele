package com.TestNGconcepts;

import org.testng.annotations.Test;

public class PriorityAttribute {
	
	@Test
	public void testAA() {
		System.out.println("This is testAA.");
	}
	
	@Test(priority = 0)
	public void testBB() {
		System.out.println("This is testBB");
	}
	
	@Test
	public void testCC() {
		System.out.println("This is testCC");
	}

}
