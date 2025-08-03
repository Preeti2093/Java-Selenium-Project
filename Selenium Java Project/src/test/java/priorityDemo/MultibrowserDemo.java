package priorityDemo;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class MultibrowserDemo {
	
	WebDriver driver = null; 		
	
	@BeforeTest
	@Parameters("browserName")
	public void setup(String browserName)
	{
		 System.out.println("Browser Name is "+ browserName);
		 
		 if(browserName.equalsIgnoreCase("chrome"))
		 {
			 driver = new ChromeDriver(); 
		 }
		 
		 if(browserName.equalsIgnoreCase("firefox"))
		 {
			 driver = new FirefoxDriver(); 
		 }
	}
	
	@Test
	public void test1() throws InterruptedException {
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(1000);
	}

	
	@AfterMethod
	@AfterTest
	public void tearDown() {
		
		driver.quit(); 
		System.out.println("Test Completed Successfully.... ");
	}
}
