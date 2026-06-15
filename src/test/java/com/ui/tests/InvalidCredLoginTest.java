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

@Listeners({ com.ui.listeners.TestListener.class })
public class InvalidCredLoginTest extends TestBase {

	Logger logger = LoggerUtility.getLogger(this.getClass());

	private static final String INVALID_EMAIL_ADDRESS = "liyav70978@cadinr.com";
	private static final String INVALID_PASSWORD = "querty";

	@Test(description = "Verify if the Proper Error message shown for User login with Invalid Credtionals is login to appliaction", groups = {
			"e2E", "Sanity", "smoke" })

	public void loginTest() {

		assertEquals(homepage.goToLoginPage().doLoginWithInvalidCreditional(INVALID_EMAIL_ADDRESS, INVALID_PASSWORD)
				.getErrorMessage(), "Authentication failed.");
	}

}
