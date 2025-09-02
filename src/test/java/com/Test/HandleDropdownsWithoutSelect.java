package com.Test;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDropdownsWithoutSelect {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.jquery-az.com/bootstrap4/demo.php?ex=79.0_1");
	driver.manage().window().maximize();
	Thread.sleep(1000);
	driver.findElement(By.id("btnDropdownDemo")).click();
	Thread.sleep(3000);
	List<WebElement> dropdownOptions1 = driver.findElements(By.xpath("//div[@class='dropdown-menu show']//a"));
	/* In the above xpath of the findElements, there is a '//a' given at the end,
	   this means we are accessing all the options with an <a> tag inside
	   the <div> tag (<div> is the main tag of the drop-down field). */
	
	System.out.println("The options in the dropdown are: ");
	int size1 = dropdownOptions1.size();
	for (int i = 0; i<size1; i++) // 'for' loop to iterate through the values of the drop-down till the end and print each.
	{
		System.out.println(dropdownOptions1.get(i).getText());
	}
	for (int i1=0; i1<size1; i1++) // 'for' loop to iterate through the values of the drop-down till the end.
	{
		if (dropdownOptions1.get(i1).getText().contains("Bootstrap 4")) {
			// 'if loop inside the for loop will click the value when the 'if' condition is met.
			System.out.println("The option that was found and clicked is: "+dropdownOptions1.get(i1).getText());
			dropdownOptions1.get(i1).click();
			break;
			/* 'break' is needed to stop the 'if' condition after once the 'if' condition is met.
			   When 'break' is not given, the 'if' will keep on checking the condition (even if it's already met once)
			   again and again till the for loop end. This will lead to an error.
			*/
		}
		}
	Thread.sleep(1000);
	driver.quit();
	}
	
	}
