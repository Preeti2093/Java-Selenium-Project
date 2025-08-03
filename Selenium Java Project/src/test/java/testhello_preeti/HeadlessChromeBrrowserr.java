package testhello_preeti;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class HeadlessChromeBrrowserr {
	
	
	@Test
	public void test()
	{
		//WebDriver driver = new ChromeDriver(); 
		ChromeOptions options = new ChromeOptions(); 
		options.addArguments("headless"); 
		WebDriver driver = new ChromeDriver(options); 
		driver.get("https://google.com");
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys("Who is Preeti??");
		driver.findElement(By.xpath("//textarea[@class='gLFyf']")).sendKeys(Keys.ENTER); 
		
		driver.close(); 
		driver.quit(); 
		System.out.println("Google search completed... ");
		
	}

}
