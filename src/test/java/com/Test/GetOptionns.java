package com.Test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetOptionns {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
	    driver.get("https://demoqa.com/select-menu");
	    Select Dropdown1 = new Select(driver.findElement(By.id("oldSelectMenu")));/* We can only
	    use the 'Select' class if the drop-down has the <select> tag. */
	    
	    // For printing all the values in the dropdown, we need use a "for loop" as below:
	    List<WebElement> Options1 = Dropdown1.getOptions();
	    int Size1 = Options1.size();
	    System.out.println("The number of options in the drop-down is "+Size1);
	    System.out.println("The values/options in the drop-down are:");
	    for (int i = 0; i<Size1; i++) {
	    	System.out.println(Options1.get(i).getText());
	    }
	    
	}

}
