package com.cognizant.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Doubleclick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver  driver =new ChromeDriver();
		driver.manage().window().maximize();
		//Thread.sleep(5000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.instagram.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement usernameTextfield=wait.until(ExpectedConditions.presenceOfElementLocated(By.name("username")));
		usernameTextfield.sendKeys("sairaj");
		Thread.sleep(3000);
		//usernameTextfield.clear();
		driver.findElement(By.name("password")).sendKeys("sdfsdf");
		WebElement   loginbutton=driver.findElement(By.xpath("//button[@type='submit']"));
	          System.out.println(loginbutton.isEnabled()); 
	          System.out.println(loginbutton.isDisplayed());
	            System.out.println(usernameTextfield.getAttribute("name"));
	            System.out.println(loginbutton.getCssValue("background-color"));
	            Object widhtofloginbutton = loginbutton.getRect().width;
	            System.out.println(widhtofloginbutton);
	            int xloc=loginbutton.getLocation().x;
	            System.out.println(xloc);
	            SearchContext body = driver.findElement(By.tagName("body")).getShadowRoot();
	            Thread.sleep(3000);
	              body.findElement(By.xpath("//span[text()='Log in with Facebook']")).click();
	            
	  }

}
