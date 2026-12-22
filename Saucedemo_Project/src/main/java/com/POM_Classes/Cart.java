package com.POM_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart {
	public Cart (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
 @FindBy(id="checkout")
  private WebElement Checkout;
 
 public WebElement getCheckout() {
		return Checkout;
	}
	
}
