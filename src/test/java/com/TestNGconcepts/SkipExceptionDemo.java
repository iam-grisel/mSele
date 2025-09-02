package com.TestNGconcepts;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class SkipExceptionDemo {
	
	@Test
	public void loginTest() {
		System.out.println("loginTest");
	}
	
	@Test
	public void forgotPassword() {
		System.out.println("forgotPassword");
		throw new SkipException("The \"forgotPassword\" method is skipped.");
	}
	
	@Test
	public void logoutTest() {
		boolean logoutYesorNo = false;
		System.out.println("logoutTest");
		if (!logoutYesorNo) // You may find this simple "if-condition" a bit complicated, initially.
		/* The above negation operator(!) changes true to false and false to true.
		   This means the code inside the if block will only run if the original condition is false.
		   For more code readability we can also write "if(logoutYesorNo != true)". */
		{
			throw new SkipException("The \"logoutTest\" method is skipped.");
		}
		/* If the above if-condition is satisfied, then everything coming after and outside the if-block will be also skipped.
		   That means the below 'println' will be also skipped. */
		
		System.out.println("logoutTest was passed.");
	}

}
