package com.usecases.testing.UseCase1.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	public static ExtentReports getInstance() {
		String path = System.getProperty("user.dir") + "/reports/ExtentReport.html" ;
		
		ExtentSparkReporter reporter =  new ExtentSparkReporter(path);
		reporter.config().setDocumentTitle("Automation Testing");
		reporter.config().setReportName("UseCase1 Testing");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		return extent;
	}

}
