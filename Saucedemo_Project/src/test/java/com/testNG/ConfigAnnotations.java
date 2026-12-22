package com.testNG;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ConfigAnnotations {
	
	@BeforeSuite
	public void ConfigBS() {
		Reporter.log("Executed Before Suite");
	}
	
	@BeforeClass
	public void ConfigBC() {
		Reporter.log("Executed Before Class");
	}
   @BeforeMethod
   public void ConfigBM() {
	   Reporter.log("Executed Before Method",true);
   }
   
   
   @AfterMethod
   public void ConfigAM() {
	   Reporter.log("Executed After Method");
   }
   @AfterClass
	public void ConfigAC() {
		Reporter.log("Executed After Class");
	}
   @AfterSuite
	public void ConfigAS() {
		Reporter.log("Executed After Class");
	}
   
	
}
