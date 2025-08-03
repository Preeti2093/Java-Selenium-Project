package testhello_preeti;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import Pages.googleSeach_Actions;

public class Test_GoogleSearch_testng3 {

	static WebDriver driver = null;

	@BeforeTest

	public void setUpTest() {
		driver = new ChromeDriver();
	}

	@Test

	public static void googleSearch() {

		// create a object for Google Search_Actions

		googleSeach_Actions googleObj = new googleSeach_Actions(driver);

		// go to google.com
		driver.get("https://www.google.com/");

		googleObj.setTextSearchBox("How to do automation");

		googleObj.clickSearchButton();

	}

	@AfterTest

	public void tearDownTest() {
		driver.close();
		driver.quit(); 
		System.out.println("Google Search 3 Completed Successfully");

	}
}
