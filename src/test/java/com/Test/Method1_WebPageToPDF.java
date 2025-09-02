package com.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Pdf;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.print.PrintOptions;

public class Method1_WebPageToPDF {

	public static void main(String[] args) throws InterruptedException, IOException {
		ChromeDriver driver= new ChromeDriver(); /*Here, we give the 'ChromeDriver' class
		instead of the 'WebDriver' interface to print the webpage as PDF by calling print method
		using an object reference in the 'ChromeDriver' class. */
		driver.get("https://the-internet.herokuapp.com/");
		Thread.sleep(1000);

		Pdf PDF1 = driver.print(new PrintOptions()); /* To print webpage as PDF.
		The 'Pdf' is a class in Selenium and
		'PrintOptions()'class is used to configure print settings for a web page. */
		
		 Path PagePDFpath1 = Paths.get("./Screenshot of Full Page - Chrome/PDF1.pdf");// To create print folder and file.
		 
		Files.write(PagePDFpath1, OutputType.BYTES.convertFromBase64Png(PDF1.getContent()));
		
	}

}
