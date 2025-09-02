package com.RetryFailedTests;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.Test;

public class IRetryAnalyzerClass implements IRetryAnalyzer {
		int retryCount = 0;
		final int maxRetryCount = 4;

	@Override
	public boolean retry(ITestResult result) {
		if (retryCount < maxRetryCount) {
			System.out.println("Retrying: "+result.getName()+" with retry count: "+(retryCount+1));
			retryCount++;
			return true;
		}
		return false;
	}
}
