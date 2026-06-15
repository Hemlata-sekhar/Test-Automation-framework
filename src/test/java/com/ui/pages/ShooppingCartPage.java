package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utiltity.BroswerUtiltity;

public class ShooppingCartPage extends BroswerUtiltity {

	private static final By PROCEED_TO_CHEKOUT_BUTTON_LOCATOR=By.xpath("//p[contains(@class,'cart_navigation')]/a[@title='Proceed to checkout']");
	
	public ShooppingCartPage(WebDriver driver) {
		super(driver);
		
	}
	
	public ConfirmAddressPage goToConfrimAddresspage() {
		clickOn(PROCEED_TO_CHEKOUT_BUTTON_LOCATOR);
		return new ConfirmAddressPage(getDriver());
	}

}
