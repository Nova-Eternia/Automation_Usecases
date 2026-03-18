package com.selenium.automation.UseCase3.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	public static ExtentReports extent;
	public static ExtentSparkReporter reporter;
	
	public static ExtentReports getReport() {
		String path = System.getProperty("user.dir")+"/reports/Extent.html";
		
		reporter = new ExtentSparkReporter(path);
		reporter.config().setDocumentTitle("Selenium Testing");
		reporter.config().setReportName("Myntra UseCase Test");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		
		return extent;
	}
}
