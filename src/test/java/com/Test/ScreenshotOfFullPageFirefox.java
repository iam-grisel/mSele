package com.Test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ScreenshotOfFullPageFirefox {

	public static void main(String[] args) throws IOException {
	WebDriver driver =  new FirefoxDriver();
	driver.get("https://www.amazon.in/b/32702023031?node=32702023031&ld=AZINSOANavDesktop_T3&ref_=nav_cs_sell_T3");
	File source1 = ((FirefoxDriver)driver).getFullPageScreenshotAs(OutputType.FILE);
	File destination1 = new File("./Screenshot of Full Page - Firefox/FullPage.png");
	FileUtils.copyFile(source1, destination1);
	
	}

}
