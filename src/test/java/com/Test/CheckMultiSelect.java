package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CheckMultiSelect {

	public static void main(String[] args) {
    WebDriver driver = new ChromeDriver();
    driver.get("https://demoqa.com/select-menu");
    
    Select Dropdown1 = new Select(driver.findElement(By.id("oldSelectMenu")));
    boolean A1 = Dropdown1.isMultiple();
    /* You can also call isMultiple without storing it to a boolean variable.
       For that, just call "+ChecckMultipleSelect1.isMultiple()" inside the print statement.
     */
    System.out.println("Does this drop-down allow multiple select - "+A1);   
    
    Select Dropdown2 = new Select(driver.findElement(By.id("cars")));
    System.out.println("Does this drop-down allow multiple select - "+Dropdown2.isMultiple());
	}

}
