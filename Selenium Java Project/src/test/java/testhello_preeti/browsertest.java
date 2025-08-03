package testhello_preeti;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class browsertest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver(); 
		driver.get("http://seleniumhq.org/");
		WebElement text = driver.findElement(By.id("")); 
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		//driver.quit();
	}

}
