package com.testNG;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderText {

	@Test(dataProvider="getData")
	
	public void addEmployee(String firstname,String lastname) {
		Reporter.log("Employee is added"+" "+firstname+" "+lastname,true);
	}
	@DataProvider
	public Object[][] getData() throws Exception{
		FileInputStream fis = new FileInputStream("./src/test/resources/family.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh= wb.getSheet("Sheet1");
		int rowCount =sh.getLastRowNum();
		Object[][] objarr = new Object[rowCount][2];
		
		for(int i=0; i<rowCount; i++) {
			objarr[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
			objarr[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
		}
			wb.close();
	fis.close();
	return objarr;
		
		
		
	}
	   
	
}
