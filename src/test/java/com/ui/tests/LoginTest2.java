package com.ui.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.constant.Browser;
import com.ui.pages.HomesPage;
import com.ui.pages.LoginPage;

public class LoginTest2 {

	public static void main(String[] args) {
		
WebDriver wd= new ChromeDriver();
HomesPage homepage = new  HomesPage(Browser.CHROME, false);
LoginPage loginpage=homepage.goToLoginPage();
 loginpage.doLoginWith("liyav70978@cadinr.com","54321H");
	}

}
