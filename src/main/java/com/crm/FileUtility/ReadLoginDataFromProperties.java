package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadLoginDataFromProperties {
	public static String propertiesFile(String Key) throws IOException
	{
		//create object for properties file
		Properties prop = new Properties();
		FileInputStream fis= new FileInputStream("C:\\Users\\hp\\OneDrive\\Documents\\Eclipse\\Selenium_E5\\com.crm.OrangeHRMENE\\src\\test\\resources\\Report\\LoginData.properties");
		prop.load(fis);
		String data = prop.getProperty(Key);
		return data;
	}
}
