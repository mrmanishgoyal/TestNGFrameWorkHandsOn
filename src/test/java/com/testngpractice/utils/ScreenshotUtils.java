package com.testngpractice.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
	
	public static String captureScreenshot(
            WebDriver driver,
            String screenshotName)
            throws IOException {
	
	File srcFile = ((TakesScreenshot) driver ).getScreenshotAs(OutputType.FILE);
		String path = System.getProperty("user.dir")
						+"/screenshots/"
						+ screenshotName +"_"+ getTimestamp() 
						+".png";
		FileUtils.copyFile(srcFile, new File(path));
		return path;
			
	}
	
	public static String getTimestamp() {
	    return new SimpleDateFormat(
	            "yyyyMMdd_HHmmss")
	            .format(new Date());
	}

}
