package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
//	Create readdataproperty
	public String readDataFromProperty(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.propeties");
		Properties p = new  Properties();
		p.load(fis);
		String data =p.getProperty(key);
		
		
		return data;
		
	}
}
