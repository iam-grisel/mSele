package com.Test;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitDemo {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/dynamic_controls");
	driver.findElement(By.xpath("//button[text()='Enable']")).click();
	Wait <WebDriver> wait = new FluentWait<WebDriver>(driver)
	.withTimeout(Duration.ofSeconds(5))
	.pollingEvery(Duration.ofSeconds(1))
	.ignoring(NoSuchElementException.class);
	WebElement textMessage = wait.until(ExpectedConditions
	.visibilityOfElementLocated(By.xpath("//p[text()=\"It's enabled!\"]")));
	System.out.println("The text shown after clicking the Enable button is - "+textMessage.getText());
	}

}
