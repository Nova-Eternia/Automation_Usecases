package com.selenium.automation.UseCase3.testClasses;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import com.selenium.automation.UseCase3.base.BaseTest;
import com.selenium.automation.UseCase3.pages.CartPage;
import com.selenium.automation.UseCase3.pages.LandingPage;
import com.selenium.automation.UseCase3.pages.ProductPage;
import com.selenium.automation.UseCase3.pages.SearchPage;

public class MinimumTest extends BaseTest {
	
	public LandingPage landing;
	public SearchPage search;
	public ProductPage product;
	public CartPage cart;
	
	String searchItem = "shoes";
	int quantity = 3;
	
	@BeforeClass
	public void atClassStart() {
		landing = new LandingPage(driver);
		search  = new SearchPage(driver);
		product = new ProductPage(driver);
		cart    = new CartPage(driver);
	}
	
	@Test
	public void TC_01_SearchAndVerifyProduct() throws InterruptedException {
		// Searching Product.
		landing.searchProduct(searchItem);
		// Verifying Product.
		Thread.sleep(1000L);
		System.out.println(driver.getCurrentUrl());
		Assert.assertTrue(driver.getCurrentUrl().contains(searchItem));
	}
	
	@Test
	public void TC_02_SelectProductAndAddToBag() throws Exception {
		// Select First Product
		String brandName = search.selectFirstProduct();
		// Verifying Product.
		Assert.assertTrue(driver.getCurrentUrl().contains(searchItem));
		
		// Switch the window
		Set<String> windowIDs = driver.getWindowHandles();
		Iterator<String> itr = windowIDs.iterator();
		String parentID = itr.next();
		String childID  = itr.next();
		driver.switchTo().window(childID);
		
		// select product Size.
		product.chooseSize("7");
		product.addToCart();
		product.clickBagLogo();
		System.out.println("Brand Name : " + brandName);
		
		// verigy cart product
		String url = driver.getCurrentUrl();
		System.out.println(url);
		Thread.sleep(2000L);
		boolean isInCart = cart.verifyAddToCart(brandName);
		System.out.println("Product Is In Cart or not : " + isInCart);
		Assert.assertTrue(isInCart);
	}
	
	@Test
	public void TC_03_QuantityIncreasedAndPriceVerification() throws InterruptedException {		
		int singleItemPrice = cart.getPrice();
		System.out.println(singleItemPrice);
		
		cart.setQuantity(quantity);
		
		wait.until(driver -> cart.getPrice() != singleItemPrice);
		int increasedPrice = cart.getPrice();
		System.out.println(increasedPrice);

		Assert.assertEquals(singleItemPrice * quantity, increasedPrice);
	}
}
