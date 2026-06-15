package com.ui.tests;

import static com.constant.Browser.CHROME;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.constant.Browser;
import com.ui.pages.HomesPage;
import com.utiltity.BroswerUtiltity;
import com.utiltity.LambdaTestUtility;
import com.utiltity.LoggerUtility;

public class TestBase {
	protected HomesPage homepage;
	Logger logger = LoggerUtility.getLogger(this.getClass());
	private boolean isLambdaTest ;
	

	@Parameters({"browser" ,"isLambdaTest" ,"isHeadless"})
	@BeforeMethod(description = " Load the homepage of the website")

	public void setup(
			@Optional("chrome") String browser ,
			@Optional("false")boolean isLambdaTest,
			@Optional("false")boolean isHeadless,
			ITestResult result) {
		
		this.isLambdaTest= isLambdaTest;
		WebDriver lambdaDriver;
		
		if(isLambdaTest) {
			lambdaDriver=	LambdaTestUtility.initilazeLambdaTestSession(browser,result.getMethod().getMethodName());
		homepage = new HomesPage(lambdaDriver);
		
		}else {
		
		logger.info("Load of the baseTest");
		homepage = new HomesPage(Browser.valueOf(browser.toUpperCase()),isHeadless);
	}
	}
	public BroswerUtiltity getInstance() {
		return homepage;
	}
	
	@AfterMethod(description="tear down the browser")
	public void tearDown() {
		if(isLambdaTest) {
			LambdaTestUtility.quitSession(); // close the browsersession on LT
		}
		else {
		 //local browser close
		homepage.quit();
		}
	}
}
