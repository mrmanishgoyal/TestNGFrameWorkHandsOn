package com.testngpractice.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	public static WebElement waitforVisibility(
			WebDriver driver,
			By locator,
			int timeout) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public static WebElement waitforClickability(
			WebDriver driver,
			WebElement element,
			int timeout) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public static boolean waitforTitleContains(
			WebDriver driver,
			String title,
			int timeout) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.titleContains(title));
	}
	
	  public static void waitForPageToLoad(WebDriver driver,int timeout) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
	        wait.until(d -> ((JavascriptExecutor) d)
	                .executeScript("return document.readyState")
	                .toString()
	                .equals("complete"));
	    }

}
