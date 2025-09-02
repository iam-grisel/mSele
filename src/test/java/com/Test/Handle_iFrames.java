package com.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Handle_iFrames {

	public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.navigate().to("https://the-internet.herokuapp.com/iframe");
			driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
			driver.switchTo().frame("mce_0_ifr"); //Code to switch to the iFrame.
			/* "frame()" supports method overloading, i.e, index, string or
			web-element(By.id, By.xPath, By.name etc.) can be passed inside "frame()"; */
			
			String text1 = driver.findElement(By.id("tinymce")).getText();
			System.out.println("The text in the inline frame is: "+text1);
			Thread.sleep(2000);
			
			//WebElement element1 = driver.findElement(By.id("tinymce"));
			/* we simply store the "driver.findElement(By.id("abc"))" to a WebElement variable "element1" here,
			so that we can call each methods that can be called with "driver.findElement(By.id("abc"))" just by using
			that variable. i.e., element1.sendKeys("Abc"), element1.clear(), element1.getText() etc. */
			//element1.clear();
			//Thread.sleep(2000);
			//element1.sendKeys("Hi bro, how are you");
			 
			driver.switchTo().defaultContent();//Code to switch out of iFrame as then only we can locate anything outside iFrame.
			String heading1 = driver.findElement(By.xpath("//h3")).getText();
			/* No need to use the whole attribute type and value everytime in the Xpath, just using the '//'
			  before the tag name will locate that element. i.e '//' Selects nodes in the DOM from the
			  current node that match the selection no matter where they are
			 */
			
			System.out.println("The text of heading 'h3' is: "+heading1);
			
			
			
			
			
			
	}

}
