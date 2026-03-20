package com.selenium.automation.UseCase3.pages;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

	WebDriver driver;
	WebDriverWait wait;

	public SearchPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".breadcrumbs-item span[class='breadcrumbs-crumb']")
	WebElement productName;

	public String selectFirstProduct() {
		List<WebElement> productList = driver.findElements(By.cssSelector("ul[class='results-base'] li"));
		String brandName = null;
		for (WebElement x : productList) {
			x.click();
			brandName = x.findElement(By.cssSelector(".product-brand")).getText();
			break;
		}
		wait.until(ExpectedConditions.elementToBeClickable(productList.get(0)));
//		productList.get(0).click();

		return brandName;
	}

	public List<String> getProductList() {
		List<WebElement> list = driver
				.findElements(By.cssSelector("ul[class='results-base'] li a div[class='product-productMetaInfo'] h3"));
		List<String> productList = list.stream().map(x -> x.getText()).collect(Collectors.toList());
		return productList;
	}
	
	public String verifyProductName() {
		wait.until(ExpectedConditions.visibilityOf(productName));
		String name = productName.getText();
		return name;
	}
	
	public boolean invalidProductVerification() {
		String expectedText = "We couldn't find any matches!";
		WebElement text = wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector(".index-infoBig"))));
		String actualText = text.getText();
		
		if (actualText.contains(expectedText)) {
			return true;
		}
		return false;
	}

}
