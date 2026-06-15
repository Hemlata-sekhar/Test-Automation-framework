package com.ui.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ui.pages.MyAccountPage;

@Listeners({ com.ui.listeners.TestListener.class })

public class SearchProductTest extends TestBase {

	private MyAccountPage myaccountpage;
	private static final String SEARCH_TERMS = "printed summer dress";

	@BeforeMethod(description = "Valid user lofs into the application ")
	public void setup() {
		myaccountpage = homepage.goToLoginPage().doLoginWith("liyav70978@cadinr.com", "54321H");

	}

	@Test(description = "Verify the correct Products are displayed", groups = { "smoke", "e2e", "sanity" })

	public void verifyProductSearchTest() {
		boolean actualResult=myaccountpage.searchProduct(SEARCH_TERMS).isAllDressNamePresntInproductList(SEARCH_TERMS);
Assert.assertEquals(actualResult, false);
	}
}
