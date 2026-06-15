package com.ui.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.constant.Environment;
import com.utiltity.JSONUtility;
import com.utiltity.PropertiesUtil;

public class MyRetryAnalyzer implements IRetryAnalyzer{

	private static final int max_number_of_attempts=Integer.parseInt(PropertiesUtil.readProperty(Environment.QA, "max_number_of_attempts"));
	private  int current_attempt=0;
	
	//private static final int Max_Number_Of_Attempts=JSONUtility.readJson(Environment.QA).getMax_Number_Of_Attempts();
	@Override
	public boolean retry(ITestResult result) {
		if(current_attempt<max_number_of_attempts) {
			current_attempt++ ;
			return true;
		}
		return false;
	}

}
