package com.testngpractice.tests;

import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.testngpractice.base.BaseTest;
import com.testngpractice.driver.DriverManager;
import com.testngpractice.pages.GooglePage;
import com.testngpractice.utils.ConfigReader;
import com.testngpractice.utils.WaitUtils;

public class test1 extends BaseTest {
	private static final Logger logger =
            LogManager.getLogger(test1.class);
	ConfigReader config = new ConfigReader();
	GooglePage googlePage;

	@Test(description = "Verify Google Title when keyword 'TestNG' is searched")
	public void testGoogle() throws InterruptedException {

		SoftAssert ex = new SoftAssert();
		logger.info("Launching Browser");
		WebDriver driver = DriverManager.getDriver();
		driver.manage().window().maximize();
		driver.get(config.getProperty("googleURL"));
		googlePage = new GooglePage(driver);
		googlePage.Search("TestNG");

		String actualTitle = "";
		String expectedTitle = "TestNG - Google Search";
		if (WaitUtils.waitforTitleContains(driver, "TestNG", 1)) {
			actualTitle = driver.getTitle();
		}
		ex.assertEquals(actualTitle, expectedTitle, "Title do not match");

		ex.assertAll();
	}
	
	@Test(description = "Verify Google Title when keyword 'Cucumber' is searched")
	public void testGoogle1() throws InterruptedException, IOException {
		SoftAssert ex = new SoftAssert();
		WebDriver driver = DriverManager.getDriver();
		driver.manage().window().maximize();
		driver.get(config.getProperty("googleURL"));
		googlePage= new GooglePage(driver);
		googlePage.Search("Cucumber");
		WaitUtils.waitForPageToLoad(driver, 20);
		String expectedTitle = "Cucumber1 - Google Search";
		String actualTitle = "";
		actualTitle = driver.getTitle();
		ex.assertEquals(actualTitle, expectedTitle, "Title do not match");		
		ex.assertAll();
	}

	@Test(description = "Verify Facebook Title ")
	public void testFacebook() throws InterruptedException {
		SoftAssert ex = new SoftAssert();
		WebDriver driver = DriverManager.getDriver();
		driver.manage().window().maximize();
		driver.get(config.getProperty("facebookURL"));
		WaitUtils.waitForPageToLoad(driver, 20);

		driver.findElement(By.name("email")).sendKeys("mr.manishgoyal", Keys.ENTER);

		String actualTitle = "";
		String expectedTitle = "Facebook";
		if (WaitUtils.waitforTitleContains(driver, "Facebook", 1)) {
			actualTitle = driver.getTitle();
		}
		ex.assertEquals(actualTitle, expectedTitle, "Title do not match");

		ex.assertAll();
	}

	

}
