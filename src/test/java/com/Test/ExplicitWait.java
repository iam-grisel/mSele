package com.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_controls");
		driver.findElement(By.xpath("//button[text()='Enable']")).click();
		WebElement Text = new WebDriverWait(driver, Duration.ofSeconds(6)).until(ExpectedConditions
		.visibilityOfElementLocated(By.xpath("//p[text()=\"It's enabled!\"]")));
		/* In the above line's xpath's value, backward slash(\) is to be used on the
		   start and end before the double quotes as the value contains single quote(It's enabled). */
		System.out.println("The text shown after clicking the Enable button is - "+Text.getText());
		driver.quit();

	}

}
