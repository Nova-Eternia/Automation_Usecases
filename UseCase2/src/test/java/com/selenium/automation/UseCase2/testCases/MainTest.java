package com.selenium.automation.UseCase2.testCases;

import org.testng.annotations.Test;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;

import com.selenium.automation.UseCase2.base.BaseTest;
import com.selenium.automation.UseCase2.pages.landing.LandingPage;
import com.selenium.automation.UseCase2.pages.product.ProductPage;

public class MainTest extends BaseTest {

	LandingPage landing;
	ProductPage product;
	
	@BeforeClass
	public void atClassStart() {
		landing = new LandingPage(driver);
		product = new ProductPage(driver);
	}
	
	@Test(priority = 1)
	public void TC_01_VerifyNevigationToProduct() {
		landing.searchProduct("shoes");
		System.out.println(driver.getCurrentUrl());
		Assert.assertTrue(driver.getCurrentUrl().contains("shoes"));
	}
	
	@Test(priority=2)
	public void TC_02_SortProductHighToLow() {
		List<WebElement> sortOptions = product.sortingProductOptions();
		System.out.println(sortOptions.stream().map(x -> x.getText()).collect(Collectors.toList()));
		product.sortProduct("High to Low");

	}
	@Test(priority=3)
	public void TC_03_VerifySortedProductHighToLow() throws InterruptedException {
		boolean sorted =  product.verifySortedProductsHTL();
		System.out.println(sorted);
		Assert.assertTrue(sorted,"Products are NOT sorted High to Low");
	}
	
	@Test(priority = 4)
	public void TC_04_SortProductLowToHigh() {
		product.sortProduct("Low to High");
	}
	
	@Test(priority = 5)
	public void TC_03_VerifySortedProductLowToHigh() throws InterruptedException {
		boolean sorted =  product.verifySortedProductsLTH();
		System.out.println(sorted);
		Assert.assertTrue(sorted,"Products are NOT sorted Low to High");
	}
}
