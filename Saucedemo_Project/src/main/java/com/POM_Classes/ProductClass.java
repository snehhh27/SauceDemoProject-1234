package com.POM_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductClass {
	public ProductClass (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	 private WebElement addToCart;
	@FindBy(xpath="//a[@role=\"button\" and @data-test=\"shopping-cart-link\"]")
	 private WebElement cart;
	
	public WebElement getAddToCart() {
		return addToCart;
	}
	public WebElement getCart() {
		return cart;
	}
	
	
	
}
