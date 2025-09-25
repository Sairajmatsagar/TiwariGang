package com.cognizant.practice;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandleDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		WebElement dayDropdwon=driver.findElement(By.id("day")) ;      
		Select s =new Select(dayDropdwon);
		s.selectByVisibleText("12");
		WebElement monthDropdown = driver.findElement(By.id("month"));
		Select s1=new Select(monthDropdown);
		List<WebElement> listofMonth = s1.getOptions();
		Iterator<WebElement> ite = listofMonth.iterator();
		while(ite.hasNext()){
			System.out.println(ite.next().getText());
		}
		System.out.println(s1.isMultiple());
		driver.quit();
	}

}
