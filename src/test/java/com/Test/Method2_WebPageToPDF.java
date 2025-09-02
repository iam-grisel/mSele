package com.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Pdf;
import org.openqa.selenium.PrintsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.print.PrintOptions;

public class Method2_WebPageToPDF {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
	
	Pdf PDF2 = ((PrintsPage) driver).print(new PrintOptions());// Type-casted with 'PrintsPage' interface.
	
	Path PagePDFpath2 = Paths.get("./Screenshot of Full Page - Chrome/PDF2.pdf");
	
	Files.write(PagePDFpath2, OutputType.BYTES.convertFromBase64Png(PDF2.getContent()));
	}

}
