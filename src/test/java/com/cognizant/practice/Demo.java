package com.cognizant.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.saucedemo.com/v1/inventory.html");
	WebElement dropdown=driver.findElement(By.className("product_sort_container"));
	Select pricedropdown= new Select(dropdown);//
	Thread.sleep(3000);
	//pricedropdown.selectByValue("za");
	//pricedropdown.selectByIndex(0);
	//pricedropdown.selectByVisibleText("Price (low to high)");
	Thread.sleep(3000);
	driver.quit();
	
	
	
	}

}
