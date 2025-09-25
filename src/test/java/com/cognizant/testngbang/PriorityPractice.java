package com.cognizant.testngbang;

import org.testng.annotations.Test;

public class PriorityPractice {
	//
	
	@Test(groups = {"sanity","regression"})
	public void TestA() {
		System.out.println("This is testA");
	}
	
	@Test(groups = "regression")
	public void TestZ() {
		System.out.println("This is testZ");
	}
	
	@Test(groups = "sanity")
	public void TestC() {
		System.out.println("This is testc");
	}
	
	@Test(groups = "regression")
	public void TestD() {
		System.out.println("This is testD");
	}
	

}
