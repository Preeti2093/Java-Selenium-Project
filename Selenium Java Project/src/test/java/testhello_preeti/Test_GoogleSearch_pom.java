package testhello_preeti;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import Pages.GoogleSearch;
import Pages.googleSeach_Actions;

public class Test_GoogleSearch_pom {

	public static void main(String[] args) throws InterruptedException {
		googleSearch();

	}

	public static void googleSearch() throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		// create a object for Google Search_Actions

		googleSeach_Actions googleObj = new googleSeach_Actions(driver);

		// go to google.com
		driver.get("https://www.google.com/");

		googleObj.setTextSearchBox("How to do automation");

		googleObj.clickSearchButton();

		driver.close();

		System.out.println("Google Search Completed Successfully");

	}
}
