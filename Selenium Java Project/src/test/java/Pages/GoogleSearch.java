package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class GoogleSearch {

	private static WebElement element = null;

	public static WebElement textbox_Search(WebDriver driver) {
		element = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
		return element;
	}
	
	public static WebElement btn_GoogleSearch(WebDriver driver) {
		element = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
		return element;
	}

}
