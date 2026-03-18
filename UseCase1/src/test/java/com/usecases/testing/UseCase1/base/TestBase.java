package com.usecases.testing.UseCase1.base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.usecases.testing.UseCase1.utilities.ExtentManager;

public class TestBase {
	public static WebDriver driver;
	public static WebDriverWait wait;
	
	public static Properties config = new Properties();
	public static Properties global = new Properties();
	public static FileInputStream file;
	
	public static ExtentReports extent = ExtentManager.getInstance();
	public static ExtentTest test;
	
	
	

	@BeforeSuite
	public void atStart() throws Exception {
		file = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/properties/config.properties");
		config.load(file);
		
		file = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/properties/global.properties");
		global.load(file);
		
		String browser = global.getProperty("browser");
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}else {
			throw new Exception("Wrong brwoser : " + browser);
		}
		
		String url = global.getProperty("websiteURL");
		if(url != null) {
			driver.get(url);
		}else {
			throw new Exception("URL is blank");
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		
	}
	
//	@AfterSuite
//	public void atEnd() throws InterruptedException{
//		if(driver != null) {
//			Thread.sleep(3000);
//			driver.quit();
//		}
//	}
//	
}
