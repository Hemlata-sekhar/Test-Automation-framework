package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import com.utiltity.BroswerUtiltity;

public class MyAccountPage extends BroswerUtiltity {

	//span[contains(text(),'Lata singh')]
	 private static final By USER_NAME_LOCATOR= By.xpath("//a[@title=\"View my customer account\"]/span");
	////input[@id='search_query_top']
	 ////button[@type='submit' ][@name='submit_search']
	 private static final By SEARCH_TEXT_BOX_LOCATOR= By.id("search_query_top");
	private static final By ADD_NEW_ADDRESS_LINK_LOCATOR= By.xpath("//a[@title=\"Add my first address\"]");
	 
	 public MyAccountPage(WebDriver driver) {
		super(driver);
		
	}
	
	public String getUserName() {
		 return getVisibleText(USER_NAME_LOCATOR);
	}
	
	public SearchResultPage searchProduct(String Product) {
		
		enterText(SEARCH_TEXT_BOX_LOCATOR, Product);
		enterSpecialKey(SEARCH_TEXT_BOX_LOCATOR, Keys.ENTER);
		 SearchResultPage  searchResultPage= new  SearchResultPage(getDriver());
		return searchResultPage;
	}

	public AddressPage goToAddAddressPage() {
		 clickOn(ADD_NEW_ADDRESS_LINK_LOCATOR);
		 AddressPage address= new AddressPage(getDriver()) ;
		return address;
	}
}
