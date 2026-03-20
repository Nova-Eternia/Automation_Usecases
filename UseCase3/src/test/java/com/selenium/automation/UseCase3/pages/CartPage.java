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

public class CartPage {

	WebDriver driver;
	WebDriverWait wait;

	public CartPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "#cartItemsList .item-base-item")
	List<WebElement> cartItemList;

	public boolean verifyAddToCart(String brandName) {
		List<String> list = cartItemList.stream()
				.map(x -> x.findElement(By.cssSelector(".itemContainer-base-brand")).getText())
				.collect(Collectors.toList());

		int n = list.size() - 1;
		while (n >= 0) {
			if (list.get(n).contains(brandName)) {
				return true;
			}
			break;
		}
		return false;
	}

	public void setQuantity(int num) throws InterruptedException {
		int n = cartItemList.size();
		
		WebElement quantity = cartItemList.get(n-1).findElement(By.cssSelector(".itemComponents-base-quantity svg"));
		wait.until(ExpectedConditions.elementToBeClickable(quantity));
		quantity.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".dialogs-base-qtyList")));
		List<WebElement> quantityList = driver.findElements(By.cssSelector(".dialogs-base-item div"));
		
		for(WebElement x : quantityList) {
			int quantityNum = Integer.parseInt(x.getText());
			if (quantityNum == num) {
				wait.until(ExpectedConditions.elementToBeClickable(x));
				x.click();
				break;
			}
		}
		
		WebElement done = driver.findElement(By.cssSelector(".css-cilza6"));
		wait.until(ExpectedConditions.elementToBeClickable(done));
		done.click();
	}
	
	public int getPrice() {
		int n = cartItemList.size();

		String price = cartItemList.get(n-1).findElement(By.cssSelector(".itemComponents-base-price div")).getText();
		int num = Integer.parseInt(price.replace("₹", "").replace(",", ""));
		return num;
	}
}
