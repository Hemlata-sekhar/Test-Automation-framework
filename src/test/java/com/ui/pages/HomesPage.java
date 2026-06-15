package com.ui.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.constant.Browser;
import static com.constant.Environment.*;
import com.utiltity.BroswerUtiltity;
import com.utiltity.JSONUtility;
import com.utiltity.LoggerUtility;

import static com.utiltity.PropertiesUtil.*;

public class HomesPage extends BroswerUtiltity {

	Logger logger = LoggerUtility.getLogger(this.getClass());

	private final By SIGN_IN_LINK_LOCATORE = By.xpath("//a[contains(text(),\"Sign in\")]");

	public HomesPage(Browser browserName, boolean isHeadless) {
		super(browserName, isHeadless);
		goToWebsite(JSONUtility.readJson(QA).getUrl());
	}

	public HomesPage(WebDriver driver) {
		super(driver);
		goToWebsite(JSONUtility.readJson(QA).getUrl());
	}

	public LoginPage goToLoginPage() {
		logger.info("Trying to perform click to go in sign page");
		clickOn(SIGN_IN_LINK_LOCATORE);
		LoginPage loginpage = new LoginPage(getDriver());
		return loginpage;
	}

	

}
