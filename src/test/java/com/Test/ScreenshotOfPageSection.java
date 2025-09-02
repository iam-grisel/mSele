package com.Test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ScreenshotOfPageSection {

	public static void main(String[] args) throws IOException {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://www.saucedemo.com");
		WebElement PageSection1 = driver.findElement(By.id("login_button_container"));
		File source1 = PageSection1.getScreenshotAs(OutputType.FILE);
		File destination1 = new File("./Screenshot of Page Sections/PageSection1.png");
		FileUtils.copyFile(source1, destination1);
		
	}

}
