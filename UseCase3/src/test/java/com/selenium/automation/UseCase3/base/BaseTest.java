package com.selenium.automation.UseCase3.base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.selenium.automation.UseCase3.utilities.ExtentManager;

public class BaseTest {

	public static WebDriver driver;
	public static WebDriverWait wait;
	
	public static Properties config = new Properties();
	public static Properties global = new Properties();
	public static FileInputStream file;
	
	public Logger logger = LogManager.getLogger(this.getClass());
	
	public static ExtentReports extent = ExtentManager.getReport();
	public static ExtentTest test;
	
	@BeforeTest
	public void atStart() throws Exception {
		
		logger.info("Loading config.properties.......");
		file = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/properties/config.properties");
		config.load(file);
		logger.info("config.properties loaded successfully........");
		
		logger.info("Loading global.properties.......");
		file = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/properties/global.properties");
		global.load(file);
		logger.info("global.properties loaded successfully........");
		
		String browser = global.getProperty("browser");
		logger.info("Getting WebDriver instance.....");
		if(browser == null) {
			throw new Exception("Browser is null ....");
		}
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			throw new Exception("Incorrect Browser name : " + browser);
		}
		
		logger.info("Getting URL.....");
		String url = global.getProperty("websiteURL");
		if(url == null) {
			throw new Exception("Website URL is null......");
		}else {
			driver.get(url);
		}
		
		logger.info("Maximizing the window.........");
		driver.manage().window().maximize();
		
		logger.info("Setting Implicit Wait for 5 seconds.......");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		logger.info("");
		wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	}
	
	@AfterTest
	public void atEnd() throws Exception{
		logger.info("Test execution completed.");
		logger.info("Closing browser session...");
		if(driver == null) {
			throw new Exception("driver is null......");
		}
		else {
			Thread.sleep(3000L);
			driver.quit();
		}
	}
}
