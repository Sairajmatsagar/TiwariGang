package com.cognizant.testngbang;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cognizant.base.BaseClass;

public class TestToSortProduct extends BaseClass{
	
	@Test
	public  void testToSortProdut() throws InterruptedException {
	  WebElement sortproduct = driver.findElement(By.className("product_sort_container"));
	  Select dropdown=new Select(sortproduct);
	  dropdown.selectByVisibleText("Price (high to low)");;
	  Thread.sleep(3000);
	  
	}
	
	


}
