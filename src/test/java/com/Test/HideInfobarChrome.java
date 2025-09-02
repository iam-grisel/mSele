package com.Test;

import java.io.IOException;
import java.util.Collections;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HideInfobarChrome {

	public static void main(String[] args) throws IOException {
	ChromeOptions chrome1 = new ChromeOptions();
	chrome1.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
	WebDriver driver =  new ChromeDriver(chrome1);
	driver.get("https://www.amazon.in/");
	
	}

}
