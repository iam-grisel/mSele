package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectSingleDropdown {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoqa.com/select-menu");
	Select select1 = new Select(driver.findElement(By.id("oldSelectMenu")));
	/* We should import the 'Select' class for doing the select process.
	   Note that the 'Select' class will only work if the tag of the element is <select>. */
	select1.selectByIndex(2);// You can choose 'selectByValue' & 'selectByVisbleText' as well.
	Thread.sleep(2000);
	select1.selectByValue("1");
	Thread.sleep(2000);
	select1.selectByVisibleText("Green");
	String text1 = driver.findElement(By.xpath("//option[text()='Green']")).getText();
	System.out.println("The value selected from the single select dropdown is - "+text1);
	Thread.sleep(2000);
	driver.quit();
	}

}
