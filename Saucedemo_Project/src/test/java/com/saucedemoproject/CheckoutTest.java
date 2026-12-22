package com.saucedemoproject;


import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.POM_Classes.Cart;

import com.POM_Classes.Checkout123;
import com.POM_Classes.LoginClass;
import com.POM_Classes.ProductClass;
import com.baseClass.BaseClass;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;
import com.utilities.WebDriverUtility;

public class CheckoutTest extends BaseClass{
   
	@Test
	public void Checkout() throws EncryptedDocumentException, IOException {

        String FIRSTNAME=excel.toReadDataFromExcel("sheet1", 1, 0);
        String LASTNAME=excel.toReadDataFromExcel("sheet1", 1, 1);
        String POSTALCODE=excel.toReadDataFromExcel("sheet1", 1, 2);
        
        
       //locate the add to cart button
		 ProductClass pc= new  ProductClass(driver);
		pc.getAddToCart().click();
		pc.getCart().click();
		
		//locate the checkout
		Cart cart= new Cart(driver);
		cart.getCheckout().click();
		
		//locate the firstName
		Checkout123 c= new Checkout123(driver);
		c.getFirstname().sendKeys("FIRSTNAME");
		
		//locate the lastName
		c.getLastname().sendKeys("LASTNAME");
		
		//locate the zipCode
		c.getPostalcode().sendKeys("POSTALCODE");

		
		//locate the element
		c.getContinue().click(); 

		
		
			   
		   
			
		

	}

}