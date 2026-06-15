package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utiltity.BroswerUtiltity;

public class LoginPage  extends   BroswerUtiltity{

	
private static final By EMAIL_TEXTBOX_LOCATOR = By.id("email");
private static final By PASSWORD_TEXTBOX_LOCATOR = By.id("passwd");
private static final By SIGN_IN_LOCATOR= By.id("SubmitLogin");

private static final By ERROR_MESSAGE=By.xpath("//div[contains(@class,'alert-danger')]/ol/li");
////div[contains(@class,'alert alert-danger')]/ol/li

	public LoginPage(WebDriver driver) {
		super(driver);


	}
	 public MyAccountPage doLoginWith(String emailAdress , String password) {
		 enterText(EMAIL_TEXTBOX_LOCATOR, emailAdress);
		 enterText(PASSWORD_TEXTBOX_LOCATOR, password);
		 clickOn(SIGN_IN_LOCATOR);
		 MyAccountPage myaccountpage= new MyAccountPage(getDriver());
		 return myaccountpage ;
	 }
	
	public LoginPage doLoginWithInvalidCreditional(String emailAdress , String password) {
		 enterText(EMAIL_TEXTBOX_LOCATOR, emailAdress);
		 enterText(PASSWORD_TEXTBOX_LOCATOR, password);
		 clickOn(SIGN_IN_LOCATOR);
		 LoginPage loginpage= new LoginPage(getDriver());
		return loginpage;
		
	}
	
	public String getErrorMessage() {
		return getVisibleText(ERROR_MESSAGE);
			
	}
	
	
	
	
	
	

}
