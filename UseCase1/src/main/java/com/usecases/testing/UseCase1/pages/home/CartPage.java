package com.usecases.testing.UseCase1.pages.home;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	
	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="div[class='css-175oi2r r-1awozwy r-18u37iz r-eu3ka r-1777fci r-1kneemv'] ")
	WebElement placeOrderBtn;

	public void clickPlaceOrder() {
		wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn));
		placeOrderBtn.click();
	}
}
