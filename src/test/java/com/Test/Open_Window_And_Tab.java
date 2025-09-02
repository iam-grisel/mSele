package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Open_Window_And_Tab {

	public static void main(String[] args) throws InterruptedException{
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	System.out.println("The title of the page in the 1st tab is - "+driver.getTitle());
	Thread.sleep(3000);
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.youtube.com/watch?v=xJvP7seZzYQ&list=PL9ucy3ZNv-8Azaii0c6yR4nMDVs0i-vBT&index=12");
	System.out.println("The title of the page in the 2nd tab is - "+driver.getTitle());
	Thread.sleep(2000);
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://demoqa.com/");
	System.out.println("The title of the page in the new window is - "+driver.getTitle());
	Thread.sleep(2000);
	driver.close();
	}
	

}
