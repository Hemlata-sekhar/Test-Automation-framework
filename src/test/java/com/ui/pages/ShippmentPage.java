package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utiltity.BroswerUtiltity;

public class ShippmentPage extends BroswerUtiltity{

	private static final By ACCEPT_TERMS_CHECKBOX_LOCATOR=By.id("uniform-cgv");
	private static final By PROCEED_TOCHECKOUT_BUTTON_LOCATOR=By.id("processCarrier");
	
	public ShippmentPage(WebDriver driver) {
		super(driver);
	}

	public PaymentPage goToPaymentPage() {
		clickOnCheckBox(ACCEPT_TERMS_CHECKBOX_LOCATOR);
		clickOn(PROCEED_TOCHECKOUT_BUTTON_LOCATOR);
		return new PaymentPage(getDriver());
		
	}
}
