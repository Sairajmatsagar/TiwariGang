package com.cognizant.testngbang;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demo {
	//@BeforeSuite-->@BeforeTest-->@BeforeClass-->@BeforeMethod-->@Test-->@AfterMethod-->@AfterClass-->@Aftertest-->@Aftersuite

	@BeforeSuite
	public void beforeSuiteCode() {
		System.out.println("Create a database connection");
	//	System.out.println("this is Before Suite code");//create connection with database//JDBC
	}
	@BeforeClass
	public void beforeClassCode() {
		System.out.println("Launch browser");
		//System.out.println("this is Before Class code");
	}
	@BeforeMethod
	public void beforeMethodCode() {
		System.out.println("Login into appplication");
	}
	
	@Test
	public void mOne() {
		//System.out.println("Normal script which contains code to add product into cart");
		System.out.println("Actual testscript code");
	}
	
	@AfterMethod
	public void afterMethodCode() {
		System.out.println("Logout from application");
		//System.out.println("This is after method code");
	}

	@AfterClass
	public void afterClassCode() {
		System.out.println("Cloase the browser");
	///	System.out.println("this is after Class code");
	}
	
	
	@AfterSuite
	public void AfterSuiteCode() {
		System.out.println("close a  database connection");
		
		//System.out.println("this is After suite  code");
	}

}
