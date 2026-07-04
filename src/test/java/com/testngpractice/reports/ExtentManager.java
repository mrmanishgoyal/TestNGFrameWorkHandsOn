package com.testngpractice.reports;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if(extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "reports/ExtentReport_"+
                            		new SimpleDateFormat(
                            	            "yyyyMMdd_HHmmss")
                            	            .format(new Date())		
                            		+".html");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }

        return extent;
    }

}
