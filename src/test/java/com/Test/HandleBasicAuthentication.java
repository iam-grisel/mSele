package com.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBasicAuthentication {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		// To handle basic authentication give "username:password@" just after "https://".
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.quit();

	}

}
