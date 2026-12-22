package com.testNG;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert1 {
	@Test
	public void demo() {
		Reporter.log("step1",true);
		Reporter.log("step2",true);
		SoftAssert sa=new SoftAssert();
		sa.assertEquals("hello","hii");
		Reporter.log("step3",true);
		Reporter.log("step4",true);
		sa.assertAll();
	}
	
}
