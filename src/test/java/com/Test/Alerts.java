package com.Test;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {
	
	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
	driver = new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	AlertMessage1();
	AcceptAlert1();
	DismissAlert1();
	TypeTextInAlert1();
	
	
	}
		public static void AlertMessage1() throws InterruptedException { 
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Thread.sleep(1000);
		Alert MessageInAlert = driver.switchTo().alert(); // "Alert" is an interface in Selenium.
		System.out.println("The alert message is - "+MessageInAlert.getText());// For getting alert message.
		MessageInAlert.dismiss();
		Thread.sleep(1000);
		System.out.println("------------------------------------------------------------------");
	}
		public static void AcceptAlert1() throws InterruptedException {
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Thread.sleep(1000);
		Alert Confirm = driver.switchTo().alert();// "Alert" is an interface in Selenium.
		System.out.println("The message in the alert pop-up is - "+Confirm.getText());
		Confirm.accept(); // For accepting an alert message.
		Thread.sleep(1000);
		String AcceptMessage = driver.findElement(By.id("result")).getText();
		System.out.println("The message after accepting the alert pop-up is - \""+AcceptMessage+"\"");
		Thread.sleep(1000);
		System.out.println("------------------------------------------------------------------");
		}
		
		public static void DismissAlert1() throws InterruptedException {
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Thread.sleep(1000);
		Alert Close = driver.switchTo().alert();// "Alert" is an interface in Selenium.
		Close.dismiss();// For dismissing an alert message.
		Thread.sleep(1000);
		String DismissMessage = driver.findElement(By.id("result")).getText();
		System.out.println("The message after dismissing the alert pop-up is - \""+DismissMessage+"\"");
		Thread.sleep(1000);
		System.out.println("------------------------------------------------------------------");
		}
		
		public static void TypeTextInAlert1() throws InterruptedException {
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Thread.sleep(1000);
		Alert TypeMessage = driver.switchTo().alert();// "Alert" is an interface in Selenium.
		Thread.sleep(1000);
		TypeMessage.sendKeys("Hi JS"); //For typing text on alert pop-up text input area.
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		System.out.println("Text typed in the alert and alert accpeted.");
		String Message = driver.findElement(By.id("result")).getText();
		System.out.println("The message after typing and accepting the alert pop-up is - \""+Message+"\"");
		Thread.sleep(1000);
		}
	
}
/* NOTE: In the case of alerts, we can call the above 4 methods and can open and
   execute each of then on new tabs or windows, but we should handle(i.e close or accept)
   each alert message pop-up before moving on to the next tab or window, bcz, Selenium need
   to handle existing alert in the current tab or window before creating a new tab or window. */

	

