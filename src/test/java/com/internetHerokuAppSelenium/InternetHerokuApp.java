package com.internetHerokuAppSelenium;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Window;
import java.nio.file.attribute.FileTime;
import java.time.Duration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

import javax.swing.plaf.basic.BasicSliderUI.ScrollListener;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.locators.RelativeLocator.RelativeBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import com.Test.Alerts;
import com.Test.GetText;

import freemarker.core._DelayedGetMessage;

public class InternetHerokuApp {

	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver;
		driver = new ChromeDriver();
//		ChromeOptions chromeOptions = new ChromeOptions();
//		chromeOptions.addArguments("--headless");
//		driver = new ChromeDriver(chromeOptions);
		driver.get("https://the-internet.herokuapp.com/");
		
//		--------------------------------------Nested Frames-----------------------------------------------
//		driver.findElement(By.linkText("Nested Frames")).click();
//		driver.navigate().refresh();
//		driver.manage().window().maximize();
//		System.out.println("The page title is: "+driver.getTitle());
//		System.out.println("The page URL is: "+driver.getCurrentUrl());
//		driver.switchTo().frame("frame-top");
//		driver.switchTo().frame("frame-left");
//		System.out.println("The left child frame text is: "+driver.findElement(By.tagName("body")).getText());
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame("frame-right");
//		System.out.println("The right child frame text is: "+driver.findElement(By.tagName("body")).getText());
//		driver.switchTo().defaultContent();
//		driver.switchTo().frame("frame-bottom");
//		System.out.println("The bottom parent frame text is: "+driver.findElement(By.tagName("body")).getText());
//		Thread.sleep(3000);
		
//		--------------------------------------Add/Remove Elements-----------------------------------------------
//		driver.findElement(By.linkText("Add/Remove Elements")).click();
//		Thread.sleep(500);
//		driver.findElement(By.cssSelector("button[onclick='addElement()']")).click();
//		Thread.sleep(1000);
//		System.out.println("The appeared button text is: "+driver.findElement(By.xpath("//button[text()='Delete']")).getText());
//		driver.findElement(By.xpath("//button[text()='Delete']")).click();
//		Thread.sleep(1000);
//		driver.navigate().back();
		
//		--------------------------------------Basic Authentication-----------------------------------------------
//		driver.findElement(By.linkText("Basic Auth"));
//		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
//		System.out.println("The text in the basic authentication page is:\n"+driver.findElement(By.xpath("//p")).getText());
		
//		--------------------------------------Broken Images-----------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/broken_images");
//		List<WebElement> imgElements = driver.findElements(By.tagName("img"));
//		@Nullable
//		String src = null;
//		String width = null;
//		for (WebElement imgElement:imgElements) {
//			src = imgElement.getDomAttribute("src");
//			System.out.println(src);
//		}
//		System.out.println("\nThe images with below details are broken:");
//		for (WebElement imgElement:imgElements) {
//			src = imgElement.getDomAttribute("src");
//			width = imgElement.getAttribute("naturalWidth");
//			if (!(src.contains("img")) && (width.equals("0"))) {
//				System.out.println("src: '"+src+"' and natural width: '"+width+"'.");
//			}			
//	}
		
//		--------------------------------------Challenging DOM-----------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/challenging_dom");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
//		WebElement dynamicElement11 = driver.findElement(By.cssSelector("a[class*='button']"));
//		dynamicElement11.click();
//		WebElement dynamicElement12 = driver.findElement(By.cssSelector("a[class*='button']"));
//		System.out.println(dynamicElement12.getText());
//		WebElement dynamicElement21 = driver.findElement(By.cssSelector("a[class*='alert']"));
//		dynamicElement21.click();
//		WebElement dynamicElement22 = driver.findElement(By.cssSelector("a[class*='alert']"));
//		System.out.println(dynamicElement22.getText());
//		WebElement dynamicElement31 = driver.findElement(By.cssSelector("a[class*='success']"));
//		dynamicElement31.click();
//		WebElement dynamicElement32 = driver.findElement(By.cssSelector("a[class*='success']"));
//		System.out.println(dynamicElement32.getText());
//		WebElement tableDynamicElement1 = driver.findElement(By.xpath("//th[text() = 'Lorem']"));
//		System.out.println(tableDynamicElement1.getText());
//		WebElement tableDynamicElement2 = driver.findElement(By.xpath("//td[text()='Iuvaret0']"));
//		System.out.println(tableDynamicElement2.getText());
//		WebElement tableDynamicElement3 = driver.findElement(By.xpath("//td[text() = 'Phaedrum0']"));
//		System.out.println(tableDynamicElement3.getText());
//		By locator1 = RelativeLocator.with(By.xpath("//a[text() = 'edit']")).toRightOf(tableDynamicElement3);
//		WebElement dynamicElement4 = driver.findElement(locator1);
//		dynamicElement4.click();
//		System.out.println(dynamicElement4.getText()+" & current URL is: "+driver.getCurrentUrl());
//		By locator2 = RelativeLocator.with(By.xpath("//a[text() = 'delete']")).toRightOf(locator1);
//		WebElement dynamicElement5 = driver.findElement(locator2);
//		dynamicElement5.click();
//		System.out.println(dynamicElement5.getText()+" & current URL is: "+driver.getCurrentUrl());
//		driver.quit();

	
//		--------------------------------------Check-boxes-----------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/checkboxes");
//		WebElement checkbox1 = driver.findElement(By.xpath("//*[@id=\"checkboxes\"]/input[1]"));
//		checkbox1.click();
//		boolean checkbox1Clicked1 = checkbox1.isSelected();
//		System.out.println("Is the checkbox1 checked (True/False): "+checkbox1Clicked1);
//		checkbox1.click();
//		boolean checkbox1Clicked2 = checkbox1.isSelected();
//		System.out.println("Is the checkbox1 checked now (True/False): "+checkbox1Clicked2);
//		driver.quit();
		
//		--------------------------------------Context Menu/Right Click-----------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/context_menu");
//		Actions rightClick = new Actions(driver);
//		WebElement element = driver.findElement(By.id("hot-spot"));
//		rightClick.contextClick(element).perform();
//		String alertMessage = driver.switchTo().alert().getText();
//		System.out.println("The message in the alert pop-up is: "+alertMessage);
//		driver.switchTo().alert().accept();
		
//		--------------------------------------Digest Authentication-----------------------------------------------
//		driver.get("https://admin:admin@the-internet.herokuapp.com/digest_auth");
//		System.out.println(driver.findElement(By.className("example")).getText());
		
//		--------------------------------------Disappearing Buttons-----------------------------------------------
//		driver.get("https://the-internet.herokuapp.com/disappearing_elements");
//		WebElement disappearingButton;
//		try {
//			System.out.println("Checking for the presence of the button...");
//			disappearingButton = driver.findElement(By.xpath("//a[text()='Gallery']"));
//			String disappearingButtonText = disappearingButton.getText();
//			System.out.println("The button is present and the button name is: "+disappearingButtonText);
//		}
//		catch (Exception nse) {
//			System.out.println("The button is not present.");	
//		}
//		finally {
//			Thread.sleep(2000);
//			driver.navigate().refresh();
//			System.out.println("%nRefreshing the page and checking again...");
//		}
//		
//		try {
//			disappearingButton = driver.findElement(By.xpath("//a[text()='Gallery']"));
//			System.out.println("The button is still present and the button name is: "+disappearingButton.getText());
//		}
//		catch (Exception nse) {
//			System.out.println("The button is still not present.");
//		}
//		
		
//		--------------------------------------Drag and drop-----------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/drag_and_drop");
//		Actions action = new Actions(driver);
//		WebElement field1 =  driver.findElement(By.xpath("//*[@id=\"column-a\"]"));
//		System.out.println("The field1 before dragging is: "+field1.getText());
//		WebElement field2 = driver.findElement(By.xpath("//*[@id=\"column-b\"]"));
//		System.out.println("The field2 before dragging is: "+field2.getText());
//		action.clickAndHold(field1).moveToElement(field2).release().build().perform();
//		System.out.println("\nThe field1 after dragging is: "+field1.getText());
//		System.out.println("The field2 after dragging is: "+field2.getText());
//		action.clickAndHold(field1).moveToElement(field2).release().build().perform();
//		System.out.println("\nThe field1 after reverse-dragging is: "+field1.getText());
//		System.out.println("The field2 after reverse-dragging is: "+field2.getText());
	
//		--------------------------------------Drag and drop-----------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/dropdown");
//		WebElement dropDown = driver.findElement(By.xpath("//*[@id=\"dropdown\"]"));
//		Select select = new Select(dropDown);
//		select.selectByIndex(1);
//		String selectedOptionName1 = select.getFirstSelectedOption().getText();
//		System.out.println("Firstly, I have selected the "+selectedOptionName1);
//		select.selectByIndex(2);
//		String selectedOptionName2 = select.getFirstSelectedOption().getText();
//		System.out.println("Secondly, I have selected the "+selectedOptionName2);
//		select.selectByIndex(1);
//		String selectedOptionName3 = select.getFirstSelectedOption().getText();
//		System.out.println("Now, I have agaian selected the "+selectedOptionName3);

//		--------------------------------------Dynamic Content-----------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/dynamic_content");
//		String content1 = driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[2]")).getText();
//		System.out.println("The content Before clicking the change button is:\n"+content1);
//		driver.findElement(By.linkText("click here")).click();
//		String content2 = driver.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[2]")).getText();
//		System.out.println("\nThe content After clicking the change button is:\n"+content2);

//		--------------------------------------Dynamic CONTROLS-----------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/dynamic_controls");
//		WebElement checkbox = driver.findElement(By.xpath("//*[@id=\"checkbox\"]"));
//		checkbox.click();
//		String checkboxText = checkbox.getText();
//		System.out.println("The name of the checkbox is: "+checkboxText);
//		WebElement checkboxAddOrRemoveButton = driver.findElement(By.xpath("//*[@id=\"checkbox-example\"]/button"));
//		checkboxAddOrRemoveButton.click();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
//		wait.until(d->driver.findElement(By.xpath("//*[@id=\"message\"]")));
//		try {
//			checkbox.click();
//		}
//		catch(Exception e) {
//			System.out.println("The checkbox was hidden.");
//		}
		
//		-----------------------------Dynamic CONTROLS(Element on page that is hidden)-----------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/dynamic_loading");
//		driver.findElement(By.partialLinkText("Example 1:")).click();
//	    String element1 = driver.findElement(By.id("finish")).getAttribute("style");
//	    System.out.println("Is the text present in the page before button click: ");
//	    if (element1.equals("")) {
//			System.out.println("Yes, the text is: "+element1);
//	    }
//		System.out.println("No. The element is present in DOM but not in the page.");
//		WebElement startButton = driver.findElement(By.xpath("//*[@id=\"start\"]/button"));
//		startButton.click();
//		Thread.sleep(8000);
//	    WebElement element2 = driver.findElement(By.id("finish"));
//	    String styleText = element2.getAttribute("style");
//	    if (styleText.equals("")) {
//			System.out.println("\nThe text in the element shown on the page after the 'Start' button click is: "+element2.getText());
//	    }
//		driver.quit();

//		------------------------------------------Entry Advertisement--------------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/entry_ad");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"modal\"]/div[2]/div[3]/p"))).click();
//        System.out.println("The text present in the page after closing the alert/pop-up is: \n\n"
//		+driver.findElement(By.className("example")).getText());
//        driver.quit();
		
//		------------------------------------------Exit Intent--------------------------------------------------
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/exit_intent");
//		Thread.sleep(1000);
//		Robot robot = new Robot();
//		robot.mouseMove(360, 300);
//		Thread.sleep(1000);
//		robot.mouseMove(360, 0);
//		Thread.sleep(1000);
//		String modalHeading = driver.findElement(By.className("modal-title")).getText();
//		System.out.println("The modal's heading is: \n\n"+modalHeading);
//		driver.findElement(By.xpath("//*[@id=\"ouibounce-modal\"]/div[2]/div[3]")).click();
		
//		-----------------------------------------File Downloader--------------------------------------------------
//		String downloadDirectory = "C:\\Users\\Public\\Files dowloaded as part of Selenium Training";
//		ChromeOptions chromeOptions = new ChromeOptions();
//		Map<String, Object> prefs = new HashMap<String, Object>(); //HashMap(a part of the Map interface) is used for key-value pairs.
//		prefs.put("download.default_directory", downloadDirectory);
//		chromeOptions.setExperimentalOption("prefs", prefs);
//		driver = new ChromeDriver(chromeOptions);
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/download");
//		driver.findElement(By.linkText("file.json")).click();
//		Thread.sleep(3000);
//		File downloadedFile = new File(downloadDirectory + File.separator + "file.json");
//		if (downloadedFile.exists()) {
//			System.out.println("File downloaded successfully.");
//		}
//		else {
//			System.out.println("File download failed.");
//		}
//		driver.quit();
		
//		-----------------------------------------File Upload--------------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/upload");
//		driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\Public\\Files dowloaded as part of Selenium Training\\file.json");
//		Thread.sleep(3000);
//		driver.findElement(By.id("file-submit")).click();
//		Thread.sleep(3000);
//		System.out.println("The uploaded file is: "+driver.findElement(By.id("uploaded-files")).getText());
		
//		-----------------------------------------Floating Menu--------------------------------------------------
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/floating_menu");
//		Thread.sleep(1000);
//		
//		//used javascript executors getBoundingClientRect method to get the size
//		//of the element and its position relative to the viewport.
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		WebElement h3element = (driver.findElement(By.xpath("//*[@id=\"content\"]/div/h3")));
//	    String script1 = "var rect = arguments[0].getBoundingClientRect(); return JSON.stringify({top: rect.top, bottom: rect.bottom, x: rect.x, y: rect.y});";
//	    String rectPropertiesJson1 = (String) js.executeScript(script1, h3element);
//		System.out.println("The size and position of h3 heading before page scroll is:\n"+rectPropertiesJson1);
//		
//	    Thread.sleep(2000);
//		js.executeScript("window.scrollBy(0,5000)", "");
//		
//		Thread.sleep(2000);
//	    String script2 = "var rect = arguments[0].getBoundingClientRect(); return JSON.stringify({top: rect.top, bottom: rect.bottom, x: rect.x, y: rect.y});";
//	    String rectPropertiesJson2 = (String) js.executeScript(script2, h3element);
//		System.out.println("\nThe size and position of h3 heading after page scroll is:\n"+rectPropertiesJson2);
//		
//		//check whether the value returned by getBoundingClientRect() contains "-" (i.e minus or -ve sign)
//		if (rectPropertiesJson2.contains("-")) {
//			System.out.println("\nThe h3 element is not visible in viewport after page scroll.");
//		}
//		else {
//			System.out.println("\nThe h3 element is visible in viewport and that after means page scroll did not happen.");
//		}
//		driver.quit();
		
		
//		-----------------------------------------iFrames--------------------------------------------------
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/iframe");
//		WebElement  iFrameElement= driver.findElement(By.id("mce_0_ifr"));
//		driver.switchTo().frame(iFrameElement);
//		String contentInsideiFrame = driver.findElement(By.id("tinymce")).getText();
//		System.out.println("The content inside the iFrame is:\n"+contentInsideiFrame);
		
		
//		-----------------------------------------Geo-location--------------------------------------------------
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/geolocation");
//		driver.findElement(By.tagName("button")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
//		driver.findElement(By.linkText("See it on Google")).click();
//		WebElement mapSearch = driver.findElement(By.id("searchboxinput"));
//		mapSearch.clear();
//		mapSearch.sendKeys("Muvattupuzha");
//		driver.findElement(By.className("pzfvzf")).click();
//		
//		// map's zoom and click is pending to be done....................
//		Thread.sleep(2000);
//		Actions action = new Actions(driver);
//		Actions e1 = action.moveByOffset(1468, 54).click().scrollByAmount(0, 200).doubleClick().doubleClick();
//		e1.build().perform();
		
		
//		-----------------------------------------Horizontal Slider--------------------------------------------------		
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/horizontal_slider");
//		WebElement slider = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/input"));
//		Actions action = new Actions(driver);
//		
//		//Mimicked the mouse click and drag, using below statement:
//		action.moveToElement(slider).clickAndHold().moveByOffset(-10, 0).moveByOffset(30, 0).moveByOffset(10, 0).click().build().perform();
//		
//		//Mimicked the mouse arrow button clicks, using below statement:
//		action.moveToElement(slider).click().keyDown(Keys.RIGHT).keyDown(Keys.LEFT).keyDown(Keys.LEFT).keyDown(Keys.LEFT).build().perform();
	
		
//		-----------------------------------------Hover--------------------------------------------------		
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/hovers");
//		WebElement  e1 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]"));
//		Actions action = new Actions(driver);
//		action.moveToElement(e1).build().perform();
//		System.out.println(e1.getText());
//		driver.findElement(By.linkText("View profile")).click();
//		System.out.println("\nThe detail page of the hovered user has the below text:\n"+driver.findElement(By.tagName("h1")).getText());
//		driver.quit();
		
//		-----------------------------------------Infinite Scroll--------------------------------------------------		
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/infinite_scroll");
//		Thread.sleep(2000);
//		Actions action = new Actions(driver);
//		action.scrollByAmount(0, 5000).build().perform();
//		Thread.sleep(2000);
//		action.scrollByAmount(0, 5000).build().perform();
//		Thread.sleep(2000);
//		action.scrollByAmount(0, 5000).build().perform();
//		Thread.sleep(2000);
		
//		-----------------------------------------Inputs(numbers)--------------------------------------------------		
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/inputs");
//		WebElement e1 = driver.findElement(By.xpath("//input[@type='number']"));
//		e1.sendKeys("123456789");
//		Thread.sleep(1000);
//		
//		//Needed to use the JavascriptExecutor to get the text value as normal getText is not working on the element
//		JavascriptExecutor js1 = (JavascriptExecutor) driver;
//		String e1Text = (String) js1.executeScript("return arguments[0].value", e1);
//		System.out.println("The content of the input field when values sent using sendkeys is:\n"+e1Text);
//		
//		Thread.sleep(1000);
//		e1.clear();
//		Actions action = new Actions(driver);
//		action.moveToElement(e1).click().keyDown(Keys.ARROW_UP).keyDown(Keys.ARROW_UP).keyDown(Keys.ARROW_UP).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).build().perform();
//		Thread.sleep(1000);
//		
//		//Needed to use the JavascriptExecutor to get the text value as normal getText is not working on the element
//		JavascriptExecutor js2 = (JavascriptExecutor) driver;
//		String e2Text = (String) js2.executeScript("return arguments[0].value", e1);
//		System.out.println("\nThe content of the input field when values sent using keyboard arrows is:\n"+e2Text);
		

//		-----------------------------------------JQuery UI Menus--------------------------------------------------		
//		ChromeOptions chromeOptions = new ChromeOptions();
//		String downloadFolder = "C:\\Users\\Public\\Files dowloaded as part of Selenium Training";
//		
//		Map<String, Object> map1 = new HashMap<String, Object>();
//		map1.put("download.default_directory", downloadFolder);
//		
//		chromeOptions.setExperimentalOption("prefs", map1);
		
//		driver = new ChromeDriver(chromeOptions);
		
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/jqueryui/menu");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
//		String S1 = driver.findElement(By.linkText("Disabled")).getText();
//		System.out.println("The text in the 'Disabled' button is:\n"+S1);
//		WebElement enabledButton = driver.findElement(By.linkText("Enabled"));
//		enabledButton.click();
//		
//		Actions action = new Actions(driver);
//		
//		WebElement downloadsOption = driver.findElement(By.linkText("Downloads"));
//		action.moveToElement(downloadsOption).build().perform();
//		
//		WebElement pdfOption = driver.findElement(By.linkText("Excel"));
//		action.moveToElement(pdfOption).click().build().perform();
//		
//		Thread.sleep(2000);
//		File file = new File(downloadFolder + File.separator + "menu.xls");
//		
//		if (file.exists()) {
//			System.out.println("\nFile downloaded successfully and the download-path is:\n"+file);
//		}
//		else {
//			System.out.println("File download failed.");
//		}
		
//		-----------------------------------------JavaScript Alerts--------------------------------------------------
//		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		
//		WebElement alertButton1 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button"));
//		alertButton1.click();
//		String alert1Message = driver.switchTo().alert().getText();
//		System.out.println("The 1st alert's content is: "+alert1Message);
//		driver.switchTo().alert().accept();
//		System.out.println("Result shown after closing the 1st modal is:   "+driver.findElement(By.id("result")).getText()+"\n");
//		
//		WebElement alertButton2 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button"));
//		alertButton2.click();
//		String alert2Message = driver.switchTo().alert().getText();
//		System.out.println("The 2nd alert's content is: "+alert2Message);
//		driver.switchTo().alert().accept();
//		System.out.println("Result shown after closing the 2nd modal is:   "+driver.findElement(By.id("result")).getText()+"\n");
//
//		WebElement alertButton3 = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button"));
//		alertButton3.click();
//		Alert alert3 = driver.switchTo().alert();
//		String alert3Message = alert3.getText();
//		alert3.sendKeys("Input added in the 3rd modal");
//		System.out.println("The 3rd alert's content is:\n"+alert3Message);
//		driver.switchTo().alert().accept();
//		System.out.println("Message typed on the 3rd modal before closing it is:   "+driver.findElement(By.id("result")).getText());

		
//		-----------------------------------------JavaScript Alerts--------------------------------------------------
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/javascript_error");
//		LogEntries logEntries = driver.manage().logs().get(LogType.BROWSER);
//		for (LogEntry logEntry : logEntries) {
//			if ((logEntry.equals("SEVERE")) || (logEntry.equals("WARNING"))) {
//				System.out.println(logEntry.getMessage());
//			}
//		}
		
		
//		-----------------------------------------Multiple Windows-------------------------------------------------
//		driver.manage().window().maximize();
//		driver.navigate().to("https://the-internet.herokuapp.com/windows");
//		driver.findElement(By.linkText("Click Here")).click();
//		Thread.sleep(1000);
//		Set<String> windowHandles = driver.getWindowHandles();
//		Iterator<String> windowIterator = windowHandles.iterator();
//		String parentWindow = windowIterator.next();
//		driver.switchTo().window(parentWindow);
//		WebElement elementInParentWindow = driver.findElement(By.id("content"));
//		System.out.println("The title in the parent window is: "+driver.getTitle());
//		System.out.println("The content in the parent window is:\n"+elementInParentWindow.getText()+"\n");
//		String childWindow = windowIterator.next();
//		driver.switchTo().window(childWindow);
//		WebElement elementInChildWindow = driver.findElement(By.xpath("/html/body"));
//		System.out.println("The title in the parent window is: "+driver.getTitle());
//		System.out.println("The content in the parent window is:\n"+elementInChildWindow.getText());
	}
}
