package com.ui.tests;

import static com.constant.Browser.CHROME;
import static org.testng.Assert.assertEquals;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ui.pages.HomesPage;
import com.ui.pojo.User;
import com.utiltity.LoggerUtility;

@Listeners({com.ui.listeners.TestListener.class})
public class LoginTest extends TestBase {

	
	Logger logger = LoggerUtility.getLogger(this.getClass());

	
//
//	@Test(description = "Verify if the valid user is login to appliaction", groups = { "e2E",
//			"Sanity " }, dataProviderClass = com.ui.dataProviders.LoginDataProvider.class, dataProvider = "LoginDataProvider")
//
//	public void loginTest(User user) {
//
//		assertEquals(homepage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),
//				"Lata singh");
//	}

	
	
	@Test(description = "Verify if the valid user is login to appliaction", groups = { "e2E",
			"Sanity " }, dataProviderClass = com.ui.dataProviders.LoginDataProvider.class, dataProvider = "LoginTestCSVDataProvider")
	public void loginCSVTest(User user) {
		// logger= LoggerUtility.getLogger(this.getClass());
		 logger.info("Started my login test");
		
		assertEquals(homepage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),
				"Lata singh");
		 logger.info(" my login test is completed");
	}
//
//	
//	
//	
//	@Test(description = "Verify if the valid user is login to appliaction", groups = { "e2E",
//			"Sanity " }, dataProviderClass = com.ui.dataProviders.LoginDataProvider.class, dataProvider = "LoginTestExcelDataProvider", retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)
//
//	public void loginExcelTest(User user) {
//	
//		assertEquals(homepage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),
//				"Lata singh");
//		
//	}
}
