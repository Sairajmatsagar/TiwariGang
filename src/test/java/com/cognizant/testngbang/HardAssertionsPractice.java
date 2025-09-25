package com.cognizant.testngbang;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssertionsPractice {
	
	
	
	@Test
	public void test1() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://onecognizant.cognizant.com/Welcome");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String actualTitle=driver.getTitle();
	    System.out.println(actualTitle);     //url      //visible test of any webelement
	    String expectedTitle="One";
	  //  Assert.assertEquals(expectedTitle, actualTitle,"result is not match");//paused -->static
	    
	    
	    SoftAssert sf=new SoftAssert();
	    
	    sf.assertEquals(actualTitle,expectedTitle);   //non static
	    System.out.println("end1");//its stops execution on failure due to that next code not executes
		
	    
	    sf.assertTrue(false);
	    System.out.println("end2");
	    
	    sf.assertAll();//--->This generates final result
	}

}
