package com.Test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ScreenshotOfWebElement {

	public static void main(String[] args) throws IOException {
	WebDriver driver =  new FirefoxDriver();
	driver.get("https://www.saucedemo.com");
	WebElement element1 = driver.findElement(By.id("login-button"));
	File source1 = element1.getScreenshotAs(OutputType.FILE);
	File destination1 =  new File("./Screenshot of Web Elements/element1.jpeg");
	FileUtils.copyFile(source1, destination1);
	}

}
