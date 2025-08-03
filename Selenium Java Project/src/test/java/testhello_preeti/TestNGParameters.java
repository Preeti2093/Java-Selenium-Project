package testhello_preeti;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNGParameters {
	
	
	
	@Test
	@Parameters({"MyName"})
	public void test1(@Optional("Preeti") String name) {
		
		System.out.println("My name is "+name );
		
	}

}
