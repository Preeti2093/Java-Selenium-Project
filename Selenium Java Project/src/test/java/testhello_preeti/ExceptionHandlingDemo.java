package testhello_preeti;

public class ExceptionHandlingDemo {
	public static void main(String[] args) {
		
		try {
		
		System.out.println("Hello World....!");
		
		int i = 1/0; 
		
		System.out.println("Program is completed");
		
		} catch(Exception exp)
		{
			System.out.println("I am inside catch block.. There is one exception here "+ exp);
			exp.printStackTrace();
		}
		
		finally {
			System.out.println("I am inside finally section"
					+ "");
		}
	}

}
