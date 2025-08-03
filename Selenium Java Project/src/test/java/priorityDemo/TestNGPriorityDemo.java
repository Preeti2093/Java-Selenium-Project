package priorityDemo;

import org.testng.annotations.Test;

public class TestNGPriorityDemo {
	
	@Test
	public void zoom()
	{
		System.out.println("Test 1 is Running ...");
	}
	
	@Test(priority = 1)
	public void test2()
	{
		System.out.println("Test 2 is Running... ");
	}
	
	@Test(priority = 2)
	public void test3()
	{
		System.out.println("Test 3 is Running.... ");
	}

}
