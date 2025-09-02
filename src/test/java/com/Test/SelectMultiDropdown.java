package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectMultiDropdown {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoqa.com/select-menu");
	Select select1 = new Select(driver.findElement(By.id("cars")));
	Thread.sleep(2000);
	select1.selectByIndex(0);
	Thread.sleep(2000);
	select1.selectByValue("audi");
	Thread.sleep(2000);
	select1.selectByContainsVisibleText("Opel");
	Thread.sleep(3000);
	select1.deSelectByContainsVisibleText("Opel");
	Thread.sleep(2000);
	select1.deselectAll();
	Thread.sleep(1000);
	driver.quit();
	}

}
