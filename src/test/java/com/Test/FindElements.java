package com.Test;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElements {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in");
	List<WebElement> Links1 = driver.findElements(By.tagName("a"));
	int length = Links1.size(); //Stored "Links1.size()" to integer variable "length".
	System.out.println("The size of the links are - "+length);
	for (int i = 0; i<length; i++) {
		System.out.println(Links1.get(i).getText());
	}
		/* The 'for' loop is used to iterate through each <a> tag in the webpage and print
		   the value against each <a> tag.
		 */
	
	}

}
