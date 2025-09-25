package com.cognizant.testngbang;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cognizant.base.BaseClass;

public class ActualCodeOfAnnotations extends BaseClass{
	
	
	@Test
	public  void testToAddToCart() {
		driver.findElement(By.xpath("//button[text()='ADD TO CART']")).click();
	}
	
	
}
