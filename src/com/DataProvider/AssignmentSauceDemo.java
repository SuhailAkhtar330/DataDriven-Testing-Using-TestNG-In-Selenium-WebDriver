

/*
1. Parameterize Using TestNG DataProvider
2. User Should Use Firefox Browser
3. Use Different Data To Parameterize
4. Pass the String Values for UserName and Password
5. TakeScreenshots for LogIn and LogOut 
6. Use DataProvider to Pass the different values using https://www.saucedemo.com/
7. Push the code to Git
*/

package com.DataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class AssignmentSauceDemo {

	public WebDriver driver;
	
	@Test(dataProvider = "SauceDemo")
	public void Assignment_TestDemoDataProvider(String UserName, String Password) throws Exception {
		
		driver = Helper.startBrowser("Firefox");
		
		driver.get("https://www.saucedemo.com/");
		Reusability.capturedScreenShot(driver, "Step 1. Login To SauceDemo Application");
		driver.findElement(By.id("user-name")).sendKeys(UserName);
		driver.findElement(By.id("password")).sendKeys(Password);
		
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		Thread.sleep(5000);
		Reusability.capturedScreenShot(driver, "Step 2. Logout of the SauceDemo Application");
		
	}
	
	@DataProvider(name = "SauceDemo")
	public Object [][] passData () {
		
		Object [][] data = new Object[6][2];
		
		data[0][0] = "standard_user";
		data[0][1] = "secret_sauce";
		
		data[1][0] = "locked_out_user";
		data[1][1] = "secret_sauce";
		
		data[2][0] = "problem_user";
		data[2][1] = "secret_sauce";
		
		data[3][0] = "performance_glitch_user";
		data[3][1] = "secret_sauce";
		
		data[4][0] = "error_user";
		data[4][1] = "secret_sauce";
		
		data[5][0] = "visual_user";
		data[5][1] = "secret_sauce";
		
		return data;
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
