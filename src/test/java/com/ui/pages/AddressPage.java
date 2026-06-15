package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ui.pojo.AddressPojo;
import com.utiltity.BroswerUtiltity;

public class AddressPage extends BroswerUtiltity {

	private static final By COMPANY_TEXTBOX_LOCATOR=By.id("company");
	private static final By ADDRESS1_TEXTBOX_LOCATOR=By.id("address1");
	private static final By ADDRESS2_TEXTBOX_LOCATOR=By.id("address2");
	private static final By CITY_TEXTBOX_LOCATOR=By.id("city");
	private static final By POST_CODE_TEXTBOX_LOCATOR=By.id("postcode");
	private static final By HOME_NO_TEXTBOX_LOCATOR=By.id("phone");
	private static final By MOBILE_NO_TEXTBOX_LOCATOR=By.id("phone_mobile");
	private static final By OTHER_INFO_TEXTBOX_LOCATOR=By.id("other");
	private static final By ADDRESS_ALIAS_TEXTBOX_LOCATOR=By.id("alias");
	private static final By STATE_DROPDOWN_LOCATOR=By.id("id_state");
	private static final By COUNTRY_DROPDOWN_LOCATOR=By.id("id_country");
	private static final By SAVE_BUTTON_LOCATOR=By.id("submitAddress");
	private static final By ADDRESS_HEADING= By.tagName("h3");
	
	public AddressPage(WebDriver driver) {
		super(driver);
		
	}
	
	public void saveAddress(AddressPojo addressPojo) {
		enterText(ADDRESS1_TEXTBOX_LOCATOR, addressPojo.getAddressLine1());
		enterText(COMPANY_TEXTBOX_LOCATOR, addressPojo.getCompany());
		enterText(ADDRESS2_TEXTBOX_LOCATOR, addressPojo.getAddressLine2());
		enterText(CITY_TEXTBOX_LOCATOR, addressPojo.getCity());
		selectFromDropDown(STATE_DROPDOWN_LOCATOR, addressPojo.getState());
		selectFromDropDown(COUNTRY_DROPDOWN_LOCATOR, "United States");
		enterText(POST_CODE_TEXTBOX_LOCATOR, addressPojo.getPostcode());
		enterText(HOME_NO_TEXTBOX_LOCATOR, addressPojo.getHomePhoneNo());
		enterText(MOBILE_NO_TEXTBOX_LOCATOR, addressPojo.getMobileNo());

		clearText(ADDRESS_ALIAS_TEXTBOX_LOCATOR);
		enterText(ADDRESS_ALIAS_TEXTBOX_LOCATOR, addressPojo.getAddressAlias());

	clickOn(SAVE_BUTTON_LOCATOR);
//	
//	String newAddress= getVisibleText(ADDRESS_HEADING);
//	 return newAddress ;
	}
	

}
