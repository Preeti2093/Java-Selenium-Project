package config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import testhello_preeti.Test_GoogleSearch_testng;

public class PropertiesFile {
	
	 static Properties prop = new Properties();
	 static String projectPath = System.getProperty("user.dir");
     static String configPath = projectPath + "/src/test/java/config/config.properties";
	public static void main(String[] args) throws IOException {
		getProperties();
		setProperties();
		getProperties();
	}
	
	public static void getProperties() throws IOException
	{		
		try {
			 
            FileInputStream input = new FileInputStream(configPath);
			prop.load(input);
			String browser = prop.getProperty("browser"); 
			System.out.println(browser);
			Test_GoogleSearch_testng.browserName = browser; 
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}
	
	public static void setProperties() throws IOException
	{
		try {
			FileOutputStream output = new FileOutputStream(configPath);
			prop.setProperty("result", "pass");
			prop.store(output, null);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

}
