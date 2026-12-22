package com.baseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.POM_Classes.LoginClass;
import com.beust.jcommander.Parameter;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;

public class BaseClass {
	public WebDriver driver = null;
	public PropertyFileUtility property = new PropertyFileUtility();
	public WebDriverUtility webdriver = new WebDriverUtility();
	public ExcelFileUtility excel = new ExcelFileUtility();

	@BeforeSuite
	public void ConfigBS() {
		Reporter.log("DB connceted", true);
	}

	@Parameters("BROWSER")
    @BeforeClass
	public void ConfigBC(String browser) throws IOException {
		String BROWSER =browser; 
				//property.readDataFromProperty("browser");
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}

		// maximizing the window
		driver.manage().window().maximize();

		// implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	@BeforeMethod
	public void ConfigBM() throws IOException {
		String URL = property.readDataFromProperty("url");
		String USERNAME = property.readDataFromProperty("username");
		String PASSWORD = property.readDataFromProperty("password");
		driver.get(URL);
		// locate the user-name
		LoginClass lc = new LoginClass(driver);
		lc.getUsername().sendKeys(USERNAME);

		// locate the password
		lc.getPassword().sendKeys(PASSWORD);

		// locate the login
		lc.getLogin().click();
	}

	@AfterMethod
	public void ConfigAM() {
		Reporter.log("Logout");
	}

	@AfterClass
	public void ConfigAC() {
		webdriver.quitTheBrowser(driver);
	}

	@AfterSuite
	public void ConfigAS() {
		Reporter.log("DB Closing", true);
	}
}
