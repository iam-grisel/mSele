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
import org.openqa.selenium.remote.RemoteWebDriver;

public class Method3_WebPageToPDF {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		Pdf PDF3 = ((RemoteWebDriver) driver).print(new PrintOptions());
		
		Path PagePDFpath1 = Paths.get("./Screenshot of Full Page - Chrome/PDF3.pdf");
	
		Files.write(PagePDFpath1, OutputType.BYTES.convertFromBase64Png(PDF3.getContent()));
	}

}
