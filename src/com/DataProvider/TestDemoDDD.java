package com.DataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import library.Reusability;

public class TestDemoDDD {

	public WebDriver driver;
	
	@Test(dataProvider = "EasyCalculation")
	public void TestingDDD(String UserName, String Password) throws Exception {
		
		driver = new ChromeDriver();
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturedScreenShot(driver, "Step 1. Login To EasyCalculation Application");
		driver.findElement(By.id("log_email")).sendKeys(UserName);
		driver.findElement(By.id("log_password")).sendKeys(Password);
		
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Thread.sleep(5000);
		Reusability.capturedScreenShot(driver, "Step 2. Logout of the Application");
	}
	
	@DataProvider(name = "EasyCalculation")
	public Object[][] passData() {
		
		Object [][] data = new Object[3][2];
		
		data[0][0] = "9378276362";
		data[0][1] = "mikebn";
		
		data[1][0] = "7567556362";
		data[1][1] = "name23";
		
		data[2][0] = "daniel@hsd";
		data[2][1] = "peace123";
		
		return data;
		
	}
	
	@AfterMethod 
	public void Done() {
		driver.quit();
	}
}
