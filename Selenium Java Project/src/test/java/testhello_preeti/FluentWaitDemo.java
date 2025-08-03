package testhello_preeti;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

public class FluentWaitDemo {
	
	@Test
	public void test()
	{
		WebDriver driver = new ChromeDriver();
		String website = "https://www.google.com/";
		driver.get(website);
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("Who is Preeti??");
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys(Keys.ENTER); 
		
		 FluentWait<WebDriver> wait = new FluentWait<>(driver)
		            .withTimeout(Duration.ofSeconds(15))           // max wait time
		            .pollingEvery(Duration.ofSeconds(2))           // check every 2 secs
		            .ignoring(NoSuchElementException.class)        // ignore this
		            .withMessage("Element not found in time!");     // custom error msg

		        // Use FluentWait to find element
		        WebElement element = wait.until(new Function<WebDriver, WebElement>() {
		            public WebElement apply(WebDriver driver) {
		                WebElement ele = driver.findElement(By.id("myElement"));
		                if (ele.isDisplayed()) {
		                    return ele;
		                }
		                return null;
		            }
		        });

		        element.click();
		
		driver.close(); 
		driver.quit(); 
		
	}

}
