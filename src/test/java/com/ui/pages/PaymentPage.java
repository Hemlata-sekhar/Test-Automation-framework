package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utiltity.BroswerUtiltity;

public class PaymentPage extends BroswerUtiltity {

//	private static final By PAYEMENT_BY_VIA_BUTTON_LOCATORE= By.xpath("//a[@title=\"Pay by bank wire\"]");
	private static final By ALERT_MESSAGE= By.xpath("//p[contains(text(),'No payment ')]");
	public PaymentPage(WebDriver driver) {
		super(driver);
	}

	public String makePayementByWire() {
		//clickOn(PAYEMENT_BY_VIA_BUTTON_LOCATORE);
		 return getVisibleText(ALERT_MESSAGE);
	}
}
