package com.Test;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllSelected_GetFirstSelected {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demoqa.com/select-menu");
	Select Dropdown1 = new Select(driver.findElement(By.id("cars")));
	Dropdown1.selectByVisibleText("Opel");
	Thread.sleep(1000);
	Dropdown1.selectByIndex(0);
	Thread.sleep(1000);
	List<WebElement> SelectedOptions1 = Dropdown1.getAllSelectedOptions();// To get all selected options in the drop-down.
	int length1 = SelectedOptions1.size();
	System.out.println("The number of selected values in the drop-down is: "+length1);
	System.out.println("The selected values in the drop-down are:");
	for (int i=0; i<length1; i++) {
		System.out.println(SelectedOptions1.get(i).getText());
	}
	System.out.println();
	System.out.println("The first selected value from the dropdown is: "+Dropdown1
	.getFirstSelectedOption().getText()); //To get and print the 1st selected value in the drop-down.
	}
	}

