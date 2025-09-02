package com.TestNGconcepts;

import org.testng.Assert;
import org.testng.annotations.Test;

public class IgnoreMissingDependenciesAttribute {
	
	@Test (enabled = true)
	public void testOne() {
		System.out.println("This is testOne.");
		Assert.fail("The \"Assert.fail\" is used to intentionally fail a method.");
	}

	@Test (dependsOnMethods = "testOne", ignoreMissingDependencies = true) //Default value of "ignoreMissingDependencies" is false.
	public void testTwo() {
		System.out.println("This is testTwo.");
	}
}
