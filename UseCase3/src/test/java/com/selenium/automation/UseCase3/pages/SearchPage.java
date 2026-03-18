package com.selenium.automation.UseCase3.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

	WebDriver driver;
	WebDriverWait wait;
	
	public SearchPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}
	
	public void selectFirstProduct() {
		List<WebElement> productList = driver.findElements(By.cssSelector("ul[class='results-base'] li"));
		
		wait.until(ExpectedConditions.elementToBeClickable(productList.get(0)));
		productList.get(0).click();
	}
}
