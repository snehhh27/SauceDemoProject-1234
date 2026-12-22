package co.program2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Program2Test {
	 @Test(groups="Regression")
	  public void demo4Test() {
		   WebDriver driver= new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		   driver.get("https://www.instagram.com");
		   Reporter.log("navigated to instagram",true);
	   }
	 
	 @Test(groups="Regression")
	  public void demo5Test() {
		   WebDriver driver= new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		   driver.get("https://www.whattsapp.com");
		   Reporter.log("navigated to whattsapp",true);
	   }
	 
	 @Test(groups="smoke")
	   public void demo6Test() {
		   WebDriver driver= new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		   driver.get("https://www.snapchat.com");
		   Reporter.log("navigated to snapchat",true);
	   }

		
		

		
	
}
