package com.cognizant.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethds {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		
//		driver.get("https://cognizantonline.sharepoint.com/sites/Be.Cognizant/SitePages/Search-Results.aspx?q=softwarerequest&k=softwarerequest");
//		Thread.sleep(10000);
	//	String sourceCode=driver.getPageSource();
	//	System.out.println(sourceCode);
//		String windowId = driver.getWindowHandle();
//		System.out.println(windowId);
//		
		driver.quit();
		
		
	}

}
