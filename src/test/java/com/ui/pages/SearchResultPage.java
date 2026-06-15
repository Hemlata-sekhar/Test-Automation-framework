package com.ui.pages;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utiltity.BroswerUtiltity;

public class SearchResultPage extends BroswerUtiltity {

	private static final By PRODUCT_LISTING_TITLE = By.xpath("//span[@class=\"lighter\"]");
	private static final By PRODUCT_LIST_NAME = By.xpath("//h5[@itemprop='name']/a");
	// h5[@itemprop='name']/a

	public SearchResultPage(WebDriver Driver) {
		super(Driver);
		// TODO Auto-generated constructor stub
	}

	public String getSearchResultTitle() {
		return getVisibleText(PRODUCT_LISTING_TITLE);
	}

	public boolean isAllDressNamePresntInproductList(String searchTerm) {
		List<String> keywords = Arrays.asList(searchTerm.toLowerCase().split(" "));
		List<String> productNameList = getAllVisibleText(PRODUCT_LISTING_TITLE);
		 boolean result=productNameList.stream()
		.anyMatch(name -> (keywords.stream().anyMatch(name.toLowerCase()::contains)));

		 return result ;
	}
	
	public ProductDetailPage clickOnTheProductAt(int index) {
	clickOn(getAllElements(PRODUCT_LIST_NAME).get(index));

	    
	ProductDetailPage productdetailspage= new ProductDetailPage(getDriver());
	return productdetailspage;
	}
}
