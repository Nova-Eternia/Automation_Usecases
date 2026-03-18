package com.selenium.automation.UseCase2.pages.product;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

	WebDriver driver;
	WebDriverWait wait;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "div[class='sort-sortBy']")
	WebElement sortProductsBox;
	
	public List<WebElement> sortingProductOptions() {
		Actions action = new Actions(driver);
		action.moveToElement(sortProductsBox).perform();
		List<WebElement> sortOptions = driver.findElements(By.cssSelector("ul[class='sort-list'] li label"));
		return sortOptions;
	}

	public void sortProduct(String sortBy) {
		List<WebElement> sortlist = sortingProductOptions();
		for (WebElement x : sortlist) {
			if (x.getText().contains(sortBy)) {
				x.click();
			}
		}
	}

	public boolean verifySortedProductsHTL() throws InterruptedException {
		Thread.sleep(2000L);
		List<WebElement> afterSortingPrice = driver.findElements(By.xpath("//span[@class='product-discountedPrice']"));
		List<String> afterSortPriceList = afterSortingPrice.stream().map(x -> x.getText())
				.collect(Collectors.toList());
		System.out.println(afterSortPriceList);
		
		List<Integer> priceList = new ArrayList<>();
		for (String x: afterSortPriceList) {
			String[] strPrice = x.split(" ");
			int price = Integer.parseInt(strPrice[1]);
			priceList.add(price);
		}
		System.out.println(priceList);
		
		for(int i = 0 ; i < priceList.size() - 1 ; i++) {
			if(priceList.get(i) < priceList.get(i+1)) {
				return false;
			}
		}
		return true;
	}
	
	public boolean verifySortedProductsLTH() throws InterruptedException {
		Thread.sleep(2000L);
		List<WebElement> sortedPrice = driver.findElements(By.xpath("//span[@class='product-discountedPrice']"));
		List<String> sortedList = sortedPrice.stream().map(x -> x.getText())
				.collect(Collectors.toList());
		System.out.println(sortedList);
		
		List<Integer> priceList = new ArrayList<>();
		for (String x: sortedList) {
			String[] strPrice = x.split(" ");
			int price = Integer.parseInt(strPrice[1]);
			priceList.add(price);
		}
		System.out.println(priceList);
		
		for(int i = 0 ; i < priceList.size() - 1 ; i++) {
			if(priceList.get(i) > priceList.get(i+1)) {
				return false;
			}
		}
		return true;
	}
}
