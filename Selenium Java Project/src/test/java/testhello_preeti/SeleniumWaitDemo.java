package testhello_preeti;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SeleniumWaitDemo {

	@Test
	public void seleniumWaits() {
		WebDriver driver = new ChromeDriver();
		String website = "https://www.google.com/";
		driver.get(website);
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("Who is Preeti??");
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys(Keys.ENTER); 
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.name("Hello"))); 
		driver.findElement(By.xpath("Hello")). click(); 
		driver.close(); 
		driver.quit(); 
		
	}

}
 