package toCheckDataProviders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginSwagLabs {
	
WebDriver driver;
	
	@Test(dataProvider = "loginData3", dataProviderClass = toCheckDataProviders.DataProviders.class) //To call the data-provider to the 'loginProcess' method.
	public void loginProcess(String username1, String password1) throws InterruptedException {
		//Parameterize user name & Password. (String username1, String password1)
		
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//add the parameters in the sendKeys to remove hard coding:
		driver.findElement(By.id("user-name")).sendKeys(username1);
		driver.findElement(By.id("password")).sendKeys(password1);
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(3000);
		String URL1 = driver.getCurrentUrl();
		if (URL1.equals("https://www.saucedemo.com/inventory.html"))
			// The 'string-variable.equals("value")' is used because the 'if condition' statement won't accept string by default. 
		{
			System.out.println("User logged in successfully.");
		}
		else {
			System.out.println("User login failed due to wrong username or password.");
		}
	}
	
	// Method 1 to use data provider:
	@DataProvider(name = "loginData1")
	
	// A 2D array of objects. here 'Object[][]' is part of syntax. We cannot modify it to 'Obj1':
	public Object[][] testdata1() {
		//We can make Object[][]'s type to integer, string, boolean etc.
		//In the below code we return the 2D array 'data1' with objects in string type.
		Object[][] data1 = new String[2][2];
		data1[0][0] = "standard_user";
		data1[0][1] = "secret_sauce";
		data1[1][0] = "wrong username";
		data1[1][1] = "wrong password";
		return data1;
	}
	
	// Method 2 to use data provider:
	@DataProvider(name = "loginData2")
	public Object[][] testdata2(){
		Object[][] data2 = new Object[][] {
			{"standard_user","secret_sauce"},
			{"wrong-username1","wrong-password1"},
			{"wrong-username2","wrong-password2"}
		};
		
		return data2;
		
	}
	@AfterMethod
	public void tearDown1() {
		driver.quit();
	}
}