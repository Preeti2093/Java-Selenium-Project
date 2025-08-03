package utils;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExcelDataProvider {

	static WebDriver driver = null;

	@BeforeTest

	public void setUpTest() {
		driver = new ChromeDriver();
	}

	@Test(dataProvider="testdata1")
	public void test1(String userName, String password) throws InterruptedException
	{
		System.out.println(userName + password);

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); 
		Thread.sleep(3000); 
		driver.findElement(By.name("username")).sendKeys(userName);
		driver.findElement(By.name("password")).sendKeys(password); 
		Thread.sleep(2000); 
		
	}

	@DataProvider(name = "testdata1")
	public static Object[][] getTestData() throws IOException {
		String excelPath = "/Users/preetianand/Documents/Preeti Interview Prep/MavenProjectNew/testhello_preeti/excel/TestData1.xlsx";
		Object data[][] = testData(excelPath, "Sheet1");
		return data;
	}

	public static Object[][] testData(String excelPath, String sheetName) throws IOException {
		ExcelUtils excel = new ExcelUtils(excelPath, sheetName);

		int rowCount = excel.getRowCount();
		int colCount = excel.getColCount();

		Object data[][] = new Object[rowCount - 1][colCount];

		// read all data from the excel
		for (int i = 1; i < rowCount; i++)// row start with 1- leave the header
		{
			// j - column starts from 0
			for (int j = 0; j < colCount; j++) {
				String cellData = excel.getCellDataString(i, j);
				// System.out.println("Cell Data "+ cellData);
				data[i - 1][j] = cellData;

			}
		}
		return data;
	}

}
