package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.constant.Size;
import com.utiltity.BroswerUtiltity;

public class ProductDetailPage extends BroswerUtiltity {

	private static final By SIZE_DROP_DOWN_LOCATOR = By.id("group_1");
	private static final By ADD_TO_CART_BUTTON_LOCATOR = By.name("Submit");
	private static final By PROCEED_TO_CHECKOUT_LOCATOR = By.xpath("//a[@title='Proceed to checkout']");

	public ProductDetailPage(WebDriver driver) {
		super(driver);

	}

	public ProductDetailPage changeSize(Size size) {
		selectFromDropDown(SIZE_DROP_DOWN_LOCATOR, size.toString());
		return this;
	}

	public ProductDetailPage addProductToCart() {
		clickOn(ADD_TO_CART_BUTTON_LOCATOR);
		return this;
	}

	public ShooppingCartPage proceedToCheckout() {
		
		clickOn(PROCEED_TO_CHECKOUT_LOCATOR);
		return new ShooppingCartPage(getDriver());
	}
}
