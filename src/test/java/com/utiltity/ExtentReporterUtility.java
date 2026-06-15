package com.utiltity;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterUtility {
	private static ExtentReports extentReports ;
	private static ThreadLocal<ExtentTest >extentTest= new ThreadLocal<>();
	
	public static void setupSparkReporter(String reportName) {
		ExtentSparkReporter extentSparkReporter = new   ExtentSparkReporter(System.getProperty("user.dir")+ "//"  +reportName);
		 extentReports = new ExtentReports();		
		extentReports.attachReporter(extentSparkReporter);
	}

	public static void  createExtentTest(String testname) {
		ExtentTest test= extentReports.createTest(testname);
		extentTest.set(test);
	}

	public static ExtentTest getExtentTest() {
		return extentTest.get();
	}
	
	public static void flushReport() {
		extentReports.flush();
	}
}
