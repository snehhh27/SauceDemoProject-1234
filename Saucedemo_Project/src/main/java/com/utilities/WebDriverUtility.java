package com.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
   public void maximizedTheWindow(WebDriver driver) {
	   driver.manage().window().maximize();
   }
//implicitly Wait
   public void implicitlyWait(WebDriver driver) {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	
   }
   
   //explicitly Wait
   public void explicitlyWait(WebDriver driver, WebElement element) {
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	   wait.until(ExpectedConditions.elementToBeClickable(element));
   }
   
   //explicitly wait  for loader wait
   public void explicitlyWait(WebDriver driver) {
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	   wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("oxd-form-loader")));
   }
   
	   public void switchToFrame(WebDriver driver, int index) {
		   driver.switchTo().frame(index);
	   }
		   public void switchToFrame(WebDriver driver, String id) {
			   driver.switchTo().frame(id);
		   }
		   
		   
		   public void switchToFrame(WebDriver driver, WebElement frameElement) {
			   driver.switchTo().frame(frameElement);
		   }
		   
		   
		   public void select(WebElement element, String text) {
			   Select s= new Select(element);
			   s.selectByVisibleText(text);
		   }
		   
		   public void select(WebElement element, int index) {
			   Select s= new Select(element);
			   s.selectByIndex(index);
		   }
	
		   public void select1(WebElement element, String value) {
			   Select s= new Select(element);
			   s.selectByValue(value);
		   }
		   
		   public void switchToAlertAndAccept(WebDriver driver) {
			   driver.switchTo().alert().accept();
		   }
		   
		   public void switchToAlertAndDismiss(WebDriver driver) {
			   driver.switchTo().alert().dismiss();
		   }
		   
		   
		   public String switchToAlertAndGetText(WebDriver driver) {
			  String text= driver.switchTo().alert().getText();
			  return text;
		   }
		   
		   public void switchToAlertAndSendKeys(WebDriver driver, String text) {
			   driver.switchTo().alert().sendKeys(text);
		   }
		   
		   //closing the browser
		   public void quitTheBrowser(WebDriver driver) {
			   driver.quit();
		   }
		   
		   
		   public void waitForLoaderToDisappear(WebDriver driver) {
			   
			   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			   
			   wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("oxd-lora-loader")));
		   }
		   
		   
		   
		   
		   
		   
		   
		   
   }
   

