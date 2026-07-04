package com.testngpractice.base;

import java.util.Collections;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import com.testngpractice.driver.DriverManager;

import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	@BeforeMethod
	public void setup() {	
		//WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled");
		options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
		options.setExperimentalOption("useAutomationExtension", false);	
		
		  try {
	            WebDriver driver = new ChromeDriver(options);
	            DriverManager.setDriver(driver);
	        } catch (Exception e) {
	            System.err.println("[ERROR] Failed to initialize ChromeDriver: " + e.getMessage());
	            throw e; // Rethrow to let TestNG know the setup failed
	        }
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverManager.removeDriver();		
	}

}
