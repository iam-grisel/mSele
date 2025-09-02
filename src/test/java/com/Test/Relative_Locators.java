package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Relative_Locators {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.saucedemo.com");
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.id("password")).sendKeys("secret_sauce");
	driver.findElement(By.id("login-button")).click();
	
	By backpack1 = RelativeLocator.with(By.tagName("div")).above(By.xpath("(//div[@class='inventory_item_desc'])[1]"));
	// The relative locator 'above' is used here.
	WebElement A1 = driver.findElement(backpack1);
	System.out.println("The text of the element above is: "+A1.getText());
	Thread.sleep(1000);
	
	By tshirt1 = RelativeLocator.with(By.tagName("div")).below(By.id("add-to-cart-sauce-labs-backpack"));
	// The relative locator 'below' is used here.
	WebElement A2 = driver.findElement(tshirt1);
	System.out.println("The text of the element below is: "+A2.getText());
	Thread.sleep(1000);
	
	By dollarPrice1 = RelativeLocator.with(By.tagName("div")).toLeftOf(By.id("add-to-cart-sauce-labs-backpack"));
	// The relative locator 'toLeftOf' is used here.
	WebElement A3 = driver.findElement(dollarPrice1);
	System.out.println("The text of the element on the left is: "+A3.getText());
	Thread.sleep(1000);
	
	By AddToCartButton1 = RelativeLocator.with(By.tagName("button")).toRightOf(By.xpath("(//div[@data-test='inventory-item-price'])[1]"));
	// The relative locator 'toRightOf' is used here.
	WebElement A4 = driver.findElement(AddToCartButton1);
	System.out.println("The text of the element on the right is: "+A4.getText());
	Thread.sleep(1000);
	
	By AddToCartButton2 = RelativeLocator.with(By.tagName("button")).near((By.xpath("//div[text()='29.99']")),69);
	// The relative locator 'near' with a 69px range is used here.
	WebElement A5 = driver.findElement(AddToCartButton2);
	System.out.println("The text of the element near 69px is: "+A5.getText());
	Thread.sleep(1000);
	
	By AddToCartButton3 = RelativeLocator.with(By.tagName("button")).near((By.xpath("//div[text()='29.99']")),69)
			.below(By.xpath("(//div[@class='inventory_item_desc'])[1]"));
	// The combination of relative locators 'near'(with 69px range) and 'below' is used here.
	WebElement A6 = driver.findElement(AddToCartButton3);
	System.out.println("The text of the element near and below is: "+A6.getText());
	Thread.sleep(1000);
	driver.quit();
	
	}

}
