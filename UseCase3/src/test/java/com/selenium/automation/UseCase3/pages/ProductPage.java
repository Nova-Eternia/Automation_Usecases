package com.selenium.automation.UseCase3.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
	WebDriver driver;
	WebDriverWait wait;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}

	@FindBy(css=".myntraweb-sprite.desktop-iconBag.sprites-headerBag")
	WebElement bagLogo;
	
	
	public void chooseSize(String size) throws Exception {
		List<WebElement> sizeList = driver
				.findElements(By.cssSelector("div[class='size-buttons-tipAndBtnContainer'] button p"));
		System.out.println(sizeList);
		for (WebElement x : sizeList) {

//			String splitList = x.getText().split("Rs")[0];
			System.out.println(x.getText());
			if (x.getText().contains(size)) {
				x.click();
			}
		}
	}

	public void addToCart() {
		WebElement addToCartBtn = driver.findElement(By.cssSelector(".pdp-add-to-bag"));
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".pdp-add-to-bag")));
		addToCartBtn.click();
	}
	
	public void clickBagLogo() {
		wait.until(ExpectedConditions.elementToBeClickable(bagLogo));
		bagLogo.click();
	
	}
}
