package com.selenium.automation.UseCase2.pages.landing;

import java.time.Duration;

import org.openqa.selenium.By;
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
		this.driver=driver;
		wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='desktop-query']//input")
	WebElement searchBox;
	
	@FindBy(css="a[class='desktop-submit'] span")
	WebElement searchBtn;
	
	public void searchProduct(String name) {
		wait.until(ExpectedConditions.visibilityOf(searchBox));
		searchBox.sendKeys(name);
		searchBtn.click();
	}
	public boolean invalidProduct() {
		String expectedText = " We couldn't find any matches! ";
		WebElement invalidProductText = driver.findElement(By.cssSelector("p[class='index-infoBig']"));
		if(invalidProductText.getText().contains(expectedText)) {
			return true;
		}else {
			return false;
		}
	}
}
