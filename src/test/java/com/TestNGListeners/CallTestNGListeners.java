package com.TestNGListeners;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenersTest.class)
public class CallTestNGListeners {

	@Test
	public void A_passTest() {
		Assert.assertTrue(true);
	}
	
	@Test
	public void B_failTest() {
		Assert.assertTrue(false);
	}
	
	@Test
	public void C_skipTest() {
		throw new SkipException("The \"skipTest method\" is skipped.");
	}
}
