package com.usecases.testing.UseCase1.testCases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.usecases.testing.UseCase1.base.TestBase;
import com.usecases.testing.UseCase1.pages.home.CartPage;
import com.usecases.testing.UseCase1.pages.home.HomePage;
import com.usecases.testing.UseCase1.pages.home.PurchasePage;
import com.usecases.testing.UseCase1.pages.home.SearchPage;

public class SceneriosTest extends TestBase {
	public HomePage home;
	public SearchPage search;
	public PurchasePage purchase;
	public CartPage cart;

	
	@BeforeClass
	public void atClassStart() {
		home = new HomePage(driver);
		search = new SearchPage(driver);
		purchase = new PurchasePage(driver);
		cart = new CartPage(driver);
		
		home.removeLoginBox();
	}
	
	@Test
	public void TC_01_VerifySearchDellLaptop() {
		home.search("Dell Laptop");
		System.out.println(search.verifySearch("Dell Laptop"));
		Assert.assertTrue(search.verifySearch("Dell Laptop"));
	}
	
	@Test
	public void TC_02_VerifySearchFilter() throws InterruptedException {
		search.setRange("₹50000", "₹75000");
		System.out.println(search.verifyRange("50000", "75000"));
		Assert.assertTrue(search.verifyRange("50000", "75000"));
	}

	@Test
	public void TC_03_VerifyCheckoutFlow() throws InterruptedException {
		search.selectFirstProduct();
		search.changeWindow(driver);
		purchase.addToCart();
		purchase.clickCart();
		cart.clickPlaceOrder();
	}
}
