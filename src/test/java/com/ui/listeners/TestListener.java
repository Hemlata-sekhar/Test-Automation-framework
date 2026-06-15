package com.ui.listeners;

import java.util.Arrays;

import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.ui.tests.TestBase;
import com.utiltity.BroswerUtiltity;
import com.utiltity.ExtentReporterUtility;
import com.utiltity.LoggerUtility;

public class TestListener implements ITestListener {

	Logger logger = LoggerUtility.getLogger(this.getClass());
	//ExtentSparkReporter extentSparkReporter;
	//ExtentReports extentReports;
//	ExtentTest extentTest;

	public void onTestStart(ITestResult result) {
		logger.info(result.getMethod().getMethodName());
		logger.info(result.getMethod().getDescription());
		logger.info(Arrays.toString(result.getMethod().getGroups()));
		ExtentReporterUtility.createExtentTest(result.getMethod().getMethodName());

	}

	public void onTestSuccess(ITestResult result) {
		logger.info(result.getMethod().getMethodName() + " " + " passed");

		ExtentReporterUtility.getExtentTest().log(Status.PASS, result.getMethod().getMethodName() + " " + " passed");
	}

	public void onTestFailure(ITestResult result) {
		logger.info(result.getMethod().getMethodName() + " " + "failed");
		logger.info(result.getThrowable().getMessage());
		ExtentReporterUtility.getExtentTest().log(Status.FAIL, result.getMethod().getMethodName() + " " + " failed");
		ExtentReporterUtility.getExtentTest().log(Status.FAIL, result.getThrowable().getMessage());
		Object testclass = result.getInstance();
		BroswerUtiltity browserutility = ((TestBase) testclass).getInstance();
		String screenpath = browserutility.takeScreenshot(result.getMethod().getMethodName());
		logger.info("capturing infor of failed test");
		ExtentReporterUtility.getExtentTest().addScreenCaptureFromPath(screenpath);
		logger.info("attching the screenshot to the Html");
	}

	public void onTestSkipped(ITestResult result) {
		logger.info(result.getMethod().getMethodName() + " " + " skipped");
		ExtentReporterUtility.getExtentTest().log(Status.SKIP, result.getMethod().getMethodName() + " " + " skipped");
		ExtentReporterUtility.getExtentTest().log(Status.SKIP, result.getThrowable().getMessage());
	}

	public void onStart(ITestContext context) {
		logger.info(" test suit is started ");
		ExtentReporterUtility.setupSparkReporter("report.html");
	}

	public void onFinish(ITestContext context) {
		logger.info(" test suit is completed");
		ExtentReporterUtility.flushReport();
	}
}
