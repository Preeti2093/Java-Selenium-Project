package testhello_preeti;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import Pages.googleSeach_Actions;

public class DesiredCapabilities {
	
	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless");
		options.addArguments("--incognito");
		
		WebDriver driver = new ChromeDriver(); 
		
		googleSeach_Actions googleObj = new googleSeach_Actions(driver);

		// go to google.com
		driver.get("https://www.google.com/");

		googleObj.setTextSearchBox("How to do automation");

		googleObj.clickSearchButton();

		driver.close();
		driver.quit(); 
	}

}
