package com.cognizant.testngbang;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataproviderPractice {
	@DataProvider(name="sairaj")
	public String[][] getData() {
		String [][] logindata= {{"standard_user","secret_sauce"},{"locked_out_user","secret_sauce"},{"problem_user","secret_sauce"},{"performance_glitch_user","secret_sauce"}};
		return logindata;
	}
	
	@Test(dataProvider ="sairaj" )
	public void logintest(String username,String password) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.saucedemo.com/v1/");
			 driver.findElement(By.id("user-name")).sendKeys(username);
		       driver.findElement(By.id("password")).sendKeys(password);
		       Thread.sleep(3000);
		       driver.findElement(By.id("login-button")).click();
	}

}
