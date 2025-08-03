package testhello_preeti;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Pages.googleSeach_Actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class testExtentReportBasic {

	public static void main(String[] args) {

		// Set up reporter and attach it
		ExtentSparkReporter spark = new ExtentSparkReporter("test-output/BasicReport.html");
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(spark);

		// Create tests and log results
		ExtentTest test1 = extent.createTest("Test Case 1 - Valid Login");

		test1.log(Status.INFO, "Starting the test");

		WebDriver driver = new ChromeDriver();

		// create a object for Google Search_Actions

		googleSeach_Actions googleObj = new googleSeach_Actions(driver);

		// go to google.com
		driver.get("https://www.google.com/");
		test1.pass("Browser Launched");
		
		ExtentTest test2 = extent.createTest("Test Case 2 - Enter Details");

		googleObj.setTextSearchBox("How to do automation");
		test2.pass("Search is implemented");

		googleObj.clickSearchButton();
		test2.pass("Search Button is Clicked");

		// driver.close();
		test2.fail("Browser Closed Successfully");

		test2.info("Test Completed");

		

	
		extent.flush();

	}

}
