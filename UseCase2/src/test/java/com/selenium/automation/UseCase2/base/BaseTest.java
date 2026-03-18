package com.selenium.automation.UseCase2.base;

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
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.selenium.automation.UseCase2.utilities.ExtentManager;

public class BaseTest {

	public static WebDriver driver;
	public static WebDriverWait wait;

	public static Properties config = new Properties();
	public static Properties global = new Properties();
	public static FileInputStream file;

	public static ExtentReports extent = ExtentManager.getReport();
	public static ExtentTest test;

	public Logger logger = LogManager.getLogger(this.getClass());

	@BeforeSuite
	public void atStart() throws Exception {
		logger.info("");
		logger.info("loading Config.properties........");
		file = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/properties/Config.properties");
		config.load(file);
		logger.info("Config.properties Successfully loaded........");

		logger.info("loading Global.properties........");
		file = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/properties/Global.properties");
		global.load(file);
		logger.info("Global.properties Successfully loaded........");

		String browser = global.getProperty("browser");
		logger.info("Browser specified in properties: {}", browser);
		logger.info("Initializing WebDriver instance...");
		if (browser == null) {
			throw new Exception("Browser is null.........");
		}
		if (browser.contains("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.contains("safari")) {
			driver = new SafariDriver();
		} else if (browser.contains("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.contains("edge")) {
			driver = new EdgeDriver();
		} else {
			throw new Exception("WrongBrowser -> " + browser);
		}

		String url = global.getProperty("websiteURL");
		if (url == null) {
			logger.error("Website URL not defined in global.properties");
			throw new RuntimeException("Website URL missing.");
		} else {
			logger.info("Navigating to URL: {}", url);
			driver.get(url);
		}
		logger.info("Navigation successful.");

		logger.info("Maximizing browser window...");
		driver.manage().window().maximize();
		
		logger.info("Setting implicit wait to 5 seconds...");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		logger.info("Initializing explicit wait (5 seconds)...");
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	}

	@AfterSuite
	public void atEnd() throws InterruptedException {
		logger.info("Test execution completed.");
		logger.info("Closing browser session...");
		
		if (driver != null) {
			Thread.sleep(3000L);
			driver.quit();
		    logger.info("Browser closed successfully.");
		}
		else {
		    logger.warn("Driver was null. Nothing to close.");
		}
	}
}
