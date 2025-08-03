package demoLog4J;

import org.apache.logging.log4j.Logger;

import org.apache.logging.log4j.LogManager;

public class NewLog4J {
	
	
	private static final Logger logger = LogManager.getLogger(NewLog4J.class);
	
	public static void main(String[] args) {
		
		System.out.println("..Hello World...\n");
		logger.trace("This is a trace message");
		logger.info("This is an information");
		logger.error("This is an error message"); 
		logger.warn("This is an error message"); 
		logger.fatal("This is an error message"); 
		
		System.out.println("Completed");
		
	}

}
