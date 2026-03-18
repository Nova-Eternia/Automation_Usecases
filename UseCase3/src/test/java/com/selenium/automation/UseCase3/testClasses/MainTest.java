package com.selenium.automation.UseCase3.testClasses;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.testng.Assert;
import com.selenium.automation.UseCase3.base.BaseTest;
import com.selenium.automation.UseCase3.pages.LandingPage;
import com.selenium.automation.UseCase3.pages.ProductPage;
import com.selenium.automation.UseCase3.pages.SearchPage;

public class MainTest extends BaseTest {
	public LandingPage landing;
	public SearchPage search;
	public ProductPage product;
	
	String searchItem = "shoes";
	
	@BeforeClass
	public void atClassStart() {
		landing = new LandingPage(driver);
		search  = new SearchPage(driver);
		product = new ProductPage(driver);
	}
	
	@Test
	public void TC_01_SearchAndVerifyProduct() {
		// Searching Product.
		landing.searchProduct(searchItem);
		// Verifying Product.
		System.out.println(driver.getCurrentUrl());
		Assert.assertTrue(driver.getCurrentUrl().contains(searchItem));
	}
	
	@Test
	public void TC_02_SelectProductAndAddToBag() throws Exception {
		// Select First Product
		search.selectFirstProduct();
		// Verifying Product.
		Assert.assertTrue(driver.getCurrentUrl().contains(searchItem));
		
		// Switch the window
		Set<String> windowIDs = driver.getWindowHandles();
		Iterator<String> itr = windowIDs.iterator();
		String parentID = itr.next();
		String childID  = itr.next();
		driver.switchTo().window(childID);
		
		// select product Size.
		product.chooseSize("9");
		product.addToCart();
		product.clickBagLogo();
		
	}
	
	@Test
	public void TC_03() {
		Assert.fail();
	}
	

}
