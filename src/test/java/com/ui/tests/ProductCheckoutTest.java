package com.ui.tests;

import static com.constant.Size.L;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ui.pages.SearchResultPage;

public class ProductCheckoutTest extends TestBase {

	private static final String SEARCH_TERM = "printed summer dress";
	private SearchResultPage searchResultPage;

	@BeforeMethod(description = "user logned in application and search for a product")
	public void setup() {

		searchResultPage = homepage.goToLoginPage().doLoginWith("liyav70978@cadinr.com", "54321H")
				.searchProduct(SEARCH_TERM);
	}

	@Test(description = "verify if the logged in user is able to buy the product", groups = { "e2e", "smoke",
			"sanity" })

	public void checkoutTest() {

	String result=searchResultPage.clickOnTheProductAt(0).changeSize(L).addProductToCart().proceedToCheckout().goToConfrimAddresspage().goToShipmentPage().goToPaymentPage().makePayementByWire();
	 System.out.println(result);
	 Assert.assertTrue(result.contains("No payment modules have been installed."));
	}

}
