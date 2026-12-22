package com.testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
@Test
 public void createProfile() {
	Reporter.log("hiii gayssss its mee",true);
	
}
@Test(dependsOnMethods="createProfile")
public void adddProfile() {
	Reporter.log("it's a big day for me",true);
}
	



}
