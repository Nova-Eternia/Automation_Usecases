package com.selenium.automation.UseCase3.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LandingPage {

	WebDriver driver;
	WebDriverWait wait;
	
	public LandingPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="div[class='desktop-query'] input")
	WebElement searchBox;
	
	@FindBy(css="div[class='desktop-query'] a[class='desktop-submit']")
	WebElement searchLogo;
	
	public boolean searchProduct(String item) {
	    wait.until(ExpectedConditions.visibilityOf(searchBox));
	    searchBox.sendKeys(item);

	    // Check actual input value instead of isEnabled()
	    String inputValue = searchBox.getAttribute("value");

	    if (inputValue != null && !inputValue.trim().isEmpty()) {
	        wait.until(ExpectedConditions.elementToBeClickable(searchLogo));
	        searchLogo.click();
	        wait.until(ExpectedConditions.urlContains(item.toLowerCase()));
	        return true;
	    } else {
	        return false;
	    }
	}
}
