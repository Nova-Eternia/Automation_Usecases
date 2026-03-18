package com.usecases.testing.UseCase1.pages.home;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	WebDriverWait wait; 
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		this.wait =  new WebDriverWait(driver,Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="div[class='q7ywiQ'] span[class='b3wTlE']")
	WebElement x_loginBox;
	
	@FindBy(css = "form[class='lilxh_ header-form-search'] div[class='Afujtw'] input")
	WebElement searchBox;
	
	@FindBy(css="div[class='VCplLH mIK8ju'] button[type='submit']")
	WebElement searchBtn;
	
	public void removeLoginBox() {
		wait.until(ExpectedConditions.visibilityOf(x_loginBox));
		x_loginBox.click();
	}
	
	public void search(String productName) {
		wait.until(ExpectedConditions.elementToBeClickable(searchBox));
		searchBox.sendKeys(productName);
		searchBtn.click();
	}
	
	
	
	
}
