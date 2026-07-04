package com.testngpractice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.testngpractice.utils.WaitUtils;

public class GooglePage {

	private WebDriver driver;
	private By locator = By.name("q");

	public GooglePage(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getTextFieldGoogleSearch() {

		return WaitUtils.waitforVisibility(driver, locator, 10);
	}

	public void Search(String text) {
		getTextFieldGoogleSearch().sendKeys(text, Keys.ENTER);
	}

}
