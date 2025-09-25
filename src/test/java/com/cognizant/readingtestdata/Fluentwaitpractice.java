package com.cognizant.readingtestdata;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Fluentwaitpractice {

	public static void main(String[] args) {
		WebDriver driver =new EdgeDriver();
		driver.get("https://www.zeptonow.com/pn/custard-apple-sitafal-semi-ripe/pvid/156fecc5-f2a0-4b51-8a4e-bceaccf2264a");

		driver.manage().window().maximize();
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		 Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
			       .withTimeout(Duration.ofSeconds(30L))
			       .pollingEvery(Duration.ofSeconds(5L))
			       .ignoring(NoSuchElementException.class);
		 
		WebElement addtocart = wait.until(driver1->driver1.findElement(By.xpath("//button[text()='Add To Cart']")));
		addtocart.click();
	}

}
