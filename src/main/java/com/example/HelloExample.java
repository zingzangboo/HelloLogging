package com.example;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class HelloExample{
	
	final static Logger logger = LogManager.getLogger(HelloExample.class);
	
	public static void main(String[] args) {
		logger.debug("This is debug");
		logger.info("This is info");
		logger.warn("This is warn");
		logger.error("This is error");
		logger.fatal("This is fatal");
	}
	
}