package com.ui.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ui.pages.AddressPage;
import com.ui.pages.MyAccountPage;
import com.ui.pojo.AddressPojo;
import com.utiltity.FakeAddressUtility;

public class AddNewFirstAddressTest extends TestBase {
	private MyAccountPage myAccountPage;

	private AddressPage addressPage;
	private AddressPojo addressPojo;

	@BeforeMethod(description = "Valid first user logs into the application")
	public void setUp() {
		myAccountPage = homepage.goToLoginPage().doLoginWith("liyav70978@cadinr.com", "54321H");
		addressPojo = FakeAddressUtility.getFakeAddress();
	}

	@Test
	public void addNewAddress() {

		myAccountPage.goToAddAddressPage().saveAddress(addressPojo);
	
	}

}
