package testhello_preeti;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import Pages.GoogleSearch;

public class Test_GoogleSearch {
	
	
	public static void main(String[] args) throws InterruptedException {
		googleSearch();

	}

	public static void googleSearch() throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		// go to google.com
		driver.get("https://www.google.com/");

		// enter text in search bar
		GoogleSearch.textbox_Search(driver).sendKeys("Automation Step by Step");

		Thread.sleep(1000);
		// click on Search button
		GoogleSearch.textbox_Search(driver).sendKeys(Keys.ENTER);

		Thread.sleep(1000);
		// close browser
		driver.quit();

		System.out.println("Google Search Completed Successfully");

	}
}
