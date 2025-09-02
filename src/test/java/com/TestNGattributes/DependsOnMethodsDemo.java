package com.TestNGattributes;

import org.testng.annotations.Test;

public class DependsOnMethodsDemo {

	@Test
	public void loginTest() {
		int a = 10/0; 
		System.out.println("User Login");
	}
	
	// dependsOnMethods means a method will only run after the running the method/methods given with 'dependsOnMethod'.
	@Test (dependsOnMethods = {"loginTest"}, alwaysRun = true)
	public void searchProducts() {
		System.out.println("Products Search");
	}
	
	@Test (dependsOnMethods = {"loginTest"})
	public void addToCart() {
		System.out.println("Add Products to Cart");
	}
	
	@Test (dependsOnMethods = {"loginTest"})
	public void paymentTest() {
		System.out.println("Payment Test");
	}
	
	@Test (dependsOnMethods = {"loginTest"})
	public void logoutTest() {
		System.out.println("User Logout");
	}
	
	@Test (dependsOnMethods = {"loginTest"})
	public void generateReport() {
		System.out.println("Generate Report");
	}
}
