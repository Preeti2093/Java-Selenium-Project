package testhello_preeti;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGRetry {
	@Test
	public void test1() {
		System.out.println("I am inside Test 1....");
	}
	
	@Test
	public void test2() {
		System.out.println("I am inside Test 2....");
		
		//int i=1/0;
	}
	
	
	@Test(retryAnalyzer = listeners.RetryAnalyzer.class)
	public void test3() {
		System.out.println("I am inside Test 3....Retry");
		
		Assert.assertTrue(0>1);
	}
	
	@Test
	public void test4() {
		System.out.println("I am inside Test 4....");
	}
	
	@Test
	public void test5() {
		System.out.println("I am inside Test 5....");
	}
	
	

}
