package testhello_preeti;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;


public class testNGIgnore {
	
	
	@Test
	public void test1()
	{
		System.out.println("Test 1 is running... ");
	}

	
	@Ignore
	@Test
	public void test2()
	{
		System.out.println("Test 2 is running... ");
	}

}
