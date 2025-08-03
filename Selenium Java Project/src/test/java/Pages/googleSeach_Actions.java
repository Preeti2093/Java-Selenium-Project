package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class googleSeach_Actions {
	
	
	WebDriver driver = null;  
	//creation of constructor
	
	public googleSeach_Actions(WebDriver driver) {
		this.driver = driver; 
	}
	
	By textBox_Search = By.className("gLFyf"); 
	
	public void setTextSearchBox(String text)
	{
		driver.findElement(textBox_Search).sendKeys(text);
	}
	
	public void clickSearchButton() {
		driver.findElement(textBox_Search).sendKeys(Keys.ENTER);
	}
	

}
