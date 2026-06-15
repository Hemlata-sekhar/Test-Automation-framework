package com.utiltity;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtility {
	//Global configuration/ setUp for logger
	
	//SingletonDesignPattern -only have one object
	


private LoggerUtility() {
	// constructor private in signleton ,and can be access by ststic method
}
	
public static Logger getLogger(Class<?> clazz) {
	Logger logger=null; // making the logger local so that all class should have its own logger
	if(logger==null) {
	logger=LogManager.getLogger(clazz);
	//return logger;
}
	return logger;
	
}
}
