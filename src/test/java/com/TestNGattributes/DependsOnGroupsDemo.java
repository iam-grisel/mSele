package com.TestNGattributes;

import org.testng.annotations.Test;

public class DependsOnGroupsDemo {

	@Test(groups = "login")
	public void loginTest() {
		int a = 10/0;
		System.out.println("User Login");
	}
	
	@Test(groups = "search")
	public void searchProducts() {
		System.out.println("Products Search");
	}
	
	@Test(groups = "cart", dependsOnGroups = "login", alwaysRun = true)
	public void addToCart() {
		System.out.println("Add Products to Cart");
	}
	
	@Test(groups = "payment")
	public void paymentTest() {
		System.out.println("Payment Test");
	}
	
	@Test(groups = "logout")
	public void logoutTest() {
		System.out.println("User Logout");
	}
	
	@Test(dependsOnGroups = "cart")
	public void generateReport() {
		System.out.println("Generate Report");
	}
}
