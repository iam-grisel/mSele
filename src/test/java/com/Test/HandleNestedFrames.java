package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleNestedFrames {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/nested_frames");
	driver.switchTo().frame("frame-top");
	driver.switchTo().frame("frame-left");
	String LeftFrameText1 = driver.findElement(By.tagName("body")).getText();
	System.out.println("The text in the left-frame of the main top-frame is: "+LeftFrameText1);
	Thread.sleep(1000);
	driver.switchTo().parentFrame(); // used to switch back to a parent-frame (or main-frame) from a child-frame (or sub-frame).
	driver.switchTo().frame("frame-middle");
	String MiddleFrameText1 = driver.findElement(By.id("content")).getText();
	System.out.println("The text in the middle-frame of the main top-frame is: "+MiddleFrameText1);
	Thread.sleep(1000);
	driver.switchTo().parentFrame();
	driver.switchTo().frame(2);// This time we passed index of the sub-frame, as frame()
	// supports method overloading (refer comments in Handle_iFrames.java program).
	String RightFrameText1 = driver.findElement(By.tagName("body")).getText();
	System.out.println("The text in the right-frame of the main top-frame is: "+RightFrameText1);
	
	
	driver.switchTo().defaultContent();
	driver.switchTo().frame(0);
	String BottomFrameText1 = driver.findElement(By.tagName("body")).getText();
	System.out.println("The text in the main bottom-frame is: "+BottomFrameText1);
	}

}
