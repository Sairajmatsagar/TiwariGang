package com.cognizant.practice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToWindow {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_a_target");
    System.out.println(driver.getTitle());
	WebElement iframeele = driver.findElement(By.id("iframeResult"));
    driver.switchTo().frame(iframeele);
    driver.findElement(By.linkText("Visit W3Schools!")).click();
   Set<String> windowIds = driver.getWindowHandles();   
   for(String windowid:windowIds) {  
	  driver.switchTo().window(windowid);
	   if(driver.getTitle().equals("W3Schools Online Web Tutorials")) {
		  driver.findElement(By.id("search2")).sendKeys("We Switched to another window"); 
	      Thread.sleep(3000);
	   }
	   
   }
   
}
}
