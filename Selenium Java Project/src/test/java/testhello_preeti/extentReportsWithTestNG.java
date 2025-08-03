package testhello_preeti;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Pages.googleSeach_Actions;

public class extentReportsWithTestNG {

	ExtentSparkReporter spark;
	ExtentReports extent;
	WebDriver driver = null;

	@BeforeSuite

	public void setUp() {
		// Set up reporter and attach it
		spark = new ExtentSparkReporter("test-output/BasicReport.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);
	}

	@Test
	public void test1() {
		// Create tests and log results
		ExtentTest test1 = extent.createTest("Test Case 1 - Valid Login");

		test1.log(Status.INFO, "Starting the test");

		driver = new ChromeDriver();

		// go to google.com
		driver.get("https://www.google.com/");

		test1.pass("Browser Launched");

	}

	@Test

	public void test2() {
		// create a object for Google Search_Actions

		googleSeach_Actions googleObj = new googleSeach_Actions(driver);

		ExtentTest test2 = extent.createTest("Test Case 2 - Enter Details");

		googleObj.setTextSearchBox("How to do automation");
		test2.pass("Search is implemented");

		googleObj.clickSearchButton();
		test2.pass("Search Button is Clicked");

		// driver.close();
		test2.fail("Browser Closed Successfully");

		test2.info("Test Completed");
	}

	
	@AfterSuite
	public void tearDown() {
		driver.quit(); 
		extent.flush();

	}

}
