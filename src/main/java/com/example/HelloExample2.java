package com.example;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class HelloExample2{
	
	final static Logger logger = LogManager.getLogger(HelloExample2.class);
	
	public static void main(String[] args) {
	
		HelloExample2 obj = new HelloExample2();
		
		try{
			obj.divideByZero();
		}catch(ArithmeticException ex){
			logger.error("This log contains an exception", ex);
		}
		
		
	}

	private void divideByZero(){
		int i = 10 /0;
	}
	
}