package testhello_preeti;

import org.testng.annotations.Test;

public class TestNGDependency {
	
	
	@Test(dependsOnMethods = {"test2", "test3"}, priority = 1)
	public void test1()
	{
		System.out.println("Test 1 is running.... ");
	}
	
	@Test(groups = "Hello")
	public void test2()
	{
		System.out.println("Test 2 is running.... ");
	}
	@Test(dependsOnGroups = "regression")
	public void test3()
	{
		System.out.println("Test 3 is running.... ");
	}

}
