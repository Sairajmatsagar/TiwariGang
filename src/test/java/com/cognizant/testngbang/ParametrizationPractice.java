package com.cognizant.testngbang;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametrizationPractice {
	
	@Parameters({"Don","FuskaDon"})
	@Test
	public void passingParameters(@Optional("Rishita") String user, @Optional("Rishita@1234") String pass) {
		System.out.println(user +"     "+pass);
	}

}
