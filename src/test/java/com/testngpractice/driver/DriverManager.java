package com.testngpractice.driver;

import org.openqa.selenium.WebDriver;

public class DriverManager {

	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void setDriver(WebDriver dr) {
		driver.set(dr);
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void removeDriver() {
	    WebDriver currentDriver = driver.get();
	    if (currentDriver != null) {
	        currentDriver.quit();
	        driver.remove(); // Clears the thread-local variable safely
	    }
	}

}
