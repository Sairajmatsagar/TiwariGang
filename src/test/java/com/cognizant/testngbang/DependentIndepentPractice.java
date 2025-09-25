package com.cognizant.testngbang;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependentIndepentPractice {
	@Test
	public void addToCartTest() {
		System.out.println("Proiduct is added successfully to cart");
		
	}
	
	@Test(dependsOnMethods ="addToCartTest" )
	public void removeProductFromCartTest() {
		System.out.println("Proiduct is  successfully removed from cart");
		Assert.assertTrue(false);
	}
	
	@Test(dependsOnMethods = {"addToCartTest","removeProductFromCartTest"})
	public void logout() {
		System.out.println("logout code");
	}
	
	

}
