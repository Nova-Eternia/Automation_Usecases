package com.usecases.testing.UseCase1.pages.home;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PurchasePage {

	WebDriver driver;

	public PurchasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));

	@FindBy(css="div[class='H5bs2Y'] a[class='SXucWY']")
	WebElement clickCart;
	
	public void addToCart() {
		driver.findElement(By
				.cssSelector("div[class='_1psv1zeb9 _1psv1ze0 _7dzyg20 _1psv1ze9l _1psv1ze7o _1psv1ze2u _1psv1ze53']"))
				.findElement(By.cssSelector("svg[width='24'][height='24']")).click();
	}

	public void clickCart() {
		
		wait.until(ExpectedConditions.elementToBeClickable(clickCart));
		clickCart.click();
	}
}
