package com.utiltity;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.constant.Browser;
import java.time.Duration;

public class BroswerUtiltity {
	Logger logger = LoggerUtility.getLogger(this.getClass());
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	private WebDriverWait wait;

	public WebDriver getDriver() {
		return driver.get();
	}

	public BroswerUtiltity(WebDriver driver) {

		super();
		this.driver.set(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(30L));
	}

	public BroswerUtiltity(String browser) {
		logger.info(" Launching Browsr" + browser);
		if (browser.equalsIgnoreCase("chrome")) {
			driver.set(new ChromeDriver());
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
		} else if (browser.equalsIgnoreCase("edge")) {
			driver.set(new EdgeDriver());
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
		} else {
			System.err.print("Invalid Browser name .... Please select correct browser");
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
		}
	}

	public BroswerUtiltity(Browser browserName) {

		if (browserName == Browser.CHROME) {
			driver.set(new ChromeDriver());
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
		} else if (browserName == Browser.EDGE) {
			driver.set(new ChromeDriver());
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
		} else {
			System.err.print("Invalid Browser name .... Please select correct browser");
			wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
		}
	}

	public BroswerUtiltity(Browser browserName, boolean isHeadless) {

		if (browserName == Browser.CHROME) {
			if (isHeadless) {
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--headless=old");
				options.addArguments("--window-size=1920,1080");
				driver.set(new ChromeDriver(options));
				wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
			} else {
				driver.set(new ChromeDriver());
				wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
			}
		} else if (browserName == Browser.EDGE) {
			if (isHeadless) {
				EdgeOptions options = new EdgeOptions();
				options.addArguments("--headless=old");
				options.addArguments("disable-gpu");
				driver.set(new EdgeDriver(options));
				wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
			} else {
				driver.set(new EdgeDriver());
				wait = new WebDriverWait(driver.get(), Duration.ofSeconds(30L));
			}
		}
	}

	public void goToWebsite(String url) {
		logger.info(" visiting the site" + url);
		driver.get().get(url);
	}

	public void maximizeWindow() {
		driver.get().manage().window().maximize();
	}

	public void clickOn(By locator) {
		// WebElement element = driver.get().findElement(locator);
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		element.click();

	}

	public void clickOn(WebElement element) {
		element.click();

	}

	public void clickOnCheckBox(By locator) {
		// WebElement element = driver.get().findElement(locator);
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		element.click();

	}

	public void enterText(By locatore, String textToEnter) {
		logger.info(" finding the element with the locator" + locatore);
		// WebElement element = driver.get().findElement(locatore);
		logger.info("element found and enter the locator" + textToEnter);
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locatore));
		element.sendKeys(textToEnter);
	}

	public void clearText(By textBoxLocator) {
		logger.info(" finding the element with the locator" + textBoxLocator);
		// WebElement element = driver.get().findElement(textBoxLocator);
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(textBoxLocator));
		logger.info("element found and clearing the text");
		element.clear();
	}

	public void enterSpecialKey(By locatore, Keys keyToEnter) {
		// WebElement element = driver.get().findElement(locatore);
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locatore));
		element.sendKeys(keyToEnter);
	}

	public String getVisibleText(By locator) {
		WebElement element = driver.get().findElement(locator);
		return element.getText();

	}

	public String getVisibleText(WebElement element) {
		logger.info("Returning the visible test" + element.getText());
		return element.getText();

	}

	public List<String> getAllVisibleText(By locator) {
		List<WebElement> elementList = driver.get().findElements(locator);
		List<String> visibleTextList = new ArrayList<String>();
		for (WebElement element : elementList) {
			System.out.println(getVisibleText(element));
			visibleTextList.add(getVisibleText(element));
		}
		return visibleTextList;

	}

	public List<WebElement> getAllElements(By locator) {
		List<WebElement> elementList = driver.get().findElements(locator);

		return elementList;

	}

	public String takeScreenshot(String name) {
		TakesScreenshot takescreenshot = (TakesScreenshot) driver.get();
		File screenshotdata = takescreenshot.getScreenshotAs(OutputType.FILE);
		Date date = new Date(0);
		SimpleDateFormat format = new SimpleDateFormat("HH-mm-ss");
		String timestamp = format.format(date);
		String path = "./screenshots/" + name + " - " + timestamp + ".png";
		File screenshotFile = new File(path);
		try {
			FileUtils.copyFile(screenshotdata, screenshotFile);
		} catch (IOException e) {

			e.printStackTrace();
		}
		return path;
	}

	public void quit() {
		driver.get().quit();
	}

	public void selectFromDropDown(By dropDownLocator, String optionToSelect) {

		// WebElement element=driver.get().findElement(dropDownLocator);
		// WebElement element =
		// wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownLocator));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(dropDownLocator));
		logger.info("Returning the visible test" + dropDownLocator);

		Select select = new Select(element);
		logger.info("Returning the visible test" + optionToSelect);
		select.selectByVisibleText(optionToSelect);
	}

}
