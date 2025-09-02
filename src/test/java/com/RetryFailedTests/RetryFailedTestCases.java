package com.RetryFailedTests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryFailedTestCases {
	
	@Test(retryAnalyzer = IRetryAnalyzerClass.class)
	public void retryFailedTest() {
		Assert.fail();
	}
	
	@Test
	public void passTest() {
		System.out.println("This test passed.");
	}

}
