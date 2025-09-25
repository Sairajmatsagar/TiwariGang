package com.cognizant.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouseactions {

	public static void main(String[] args) {
		WebDriver  driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.nike.com/in/");
		
		
		Actions action = new Actions(driver);
		WebElement kidsLink = driver.findElement(By.linkText("Kids"));
		
		action.moveToElement(kidsLink).perform();
		
		
		

	}

}
