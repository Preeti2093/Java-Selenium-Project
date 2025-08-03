package testhello_preeti;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Pages.googleSeach_Actions;
import config.PropertiesFile;

public class Test_GoogleSearch_testng {

	static WebDriver driver = null;
	public static String browserName  = null; 

	@BeforeTest

	public void setUpTest() throws IOException {
		PropertiesFile.getProperties();
		if (browserName.equalsIgnoreCase("chrome"))
		{
		driver = new ChromeDriver();
		}
		if (browserName.equalsIgnoreCase("firefox"))
		{
		driver = new FirefoxDriver();
		}
	}

	@Test

	public static void googleSearch() {

		// create a object for Google Search_Actions

		googleSeach_Actions googleObj = new googleSeach_Actions(driver);

		// go to google.com
		driver.get("https://www.google.com/");

		googleObj.setTextSearchBox("How to do automation");

		googleObj.clickSearchButton();
		System.out.println("Test Case Run Successfully");

	}

	@AfterTest

	public void tearDownTest() throws IOException {
		driver.close();
		PropertiesFile.setProperties();
		//driver.quit(); 

		System.out.println("Google Search Completed Successfully");

	}
}
