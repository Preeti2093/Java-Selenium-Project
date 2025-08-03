package testhello_preeti;

import org.testng.annotations.Test;
import org.testng.annotations.Test;




@Test(groups = {"AllClassTests"})
public class TestNGGrroupDemo {
	
	@Test(groups = {"sanity", "smoke"})
	public void test1()
	{
		System.out.println("Test 1 is running");
	}
	
	@Test(groups = {"regression", "smoke"})
	public void test2()
	{
		System.out.println("Test 2 is running");
	}
	
	@Test(groups = {"smoke"})
	public void test3()
	{
		System.out.println("Test 3 is running");
	}
	
	@Test(groups = {"sanity", "regression"})
	public void test4()
	{
		System.out.println("Test 4 is running");
	}
	
	@Test(groups = {"windows.regression"})
	public void test5()
	{
		System.out.println("Test 5 is running");
	}
	
	@Test(groups= {"mac.regression"})
	public void test6()
	{
		System.out.println("Test 6 is running");
	}

}
