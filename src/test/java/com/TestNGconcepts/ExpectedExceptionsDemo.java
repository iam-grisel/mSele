package com.TestNGconcepts;

import org.testng.annotations.Test;

public class ExpectedExceptionsDemo {
	
	@Test
	public void testOne() {
		int a = 1%0;
		System.out.println(a);
	}

	// 'expectedExceptions' attribute is used to handle expected exception scenarios.
	@Test(expectedExceptions = ArithmeticException.class)
	public void testTwo() {
		int b = 1%0;
		System.out.println(b);
	}
	
	/* 'expectedExceptionsMessageRegExp' is used along with 'expectedExceptions'.
		When it's used, the system will check whether the message in the exception and that in the
		expectedExceptionsMessageRegExp are same or not. If both are same, the system will handle the
		exception, else it will show error. */
	@Test(expectedExceptions = NullPointerException.class, expectedExceptionsMessageRegExp = "This is a NullPointerException123")
	public void testThree() {
		throw new NullPointerException("This is a NullPointerException123");
	}
}
