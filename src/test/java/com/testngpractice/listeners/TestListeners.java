package com.testngpractice.listeners;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.testngpractice.driver.DriverManager;
import com.testngpractice.reports.ExtentManager;
import com.testngpractice.reports.ExtentTestManager;
import com.testngpractice.utils.ScreenshotUtils;

public class TestListeners implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

		WebDriver driver = DriverManager.getDriver();

		try {
			String screenshotPath =ScreenshotUtils.captureScreenshot(driver, result.getName());
			 ExtentTestManager
             .getTest()
             .fail(result.getThrowable())
             .addScreenCaptureFromPath(
                     screenshotPath);

		} catch (IOException e) {

			e.printStackTrace();
		}
	}
	
	@Override
	public void onTestSuccess(
	        ITestResult result) {

	    ExtentTestManager.getTest()
	        .pass(
	            result.getMethod()
	                  .getDescription());
	}
	
	@Override
	public void onStart(ITestContext context) {

	    ExtentManager.getInstance();
	}
	
	@Override
	public void onTestStart(
	        ITestResult result) {

	    ExtentTest test =
	            ExtentManager.getInstance()
	                    .createTest(result.getName());

	    ExtentTestManager.setTest(test);
	}
	
	@Override
	public void onFinish(
	        ITestContext context) {

	    ExtentManager
	            .getInstance()
	            .flush();
	}

}
