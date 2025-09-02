package com.Test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageLoadTimeout {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(1));
		// To handle page load time out. You should give the above syntax before the "get(URL)".
		driver.get("https://the-internet.herokuapp.com/");
		Thread.sleep(1000);
		System.out.print(driver.getTitle());
	}

}
