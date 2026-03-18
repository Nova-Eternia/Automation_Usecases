package com.usecases.testing.UseCase1.testCases;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

import com.usecases.testing.UseCase1.base.TestBase;
import com.usecases.testing.UseCase1.pages.home.CartPage;
import com.usecases.testing.UseCase1.pages.home.HomePage;
import com.usecases.testing.UseCase1.pages.home.PurchasePage;
import com.usecases.testing.UseCase1.pages.home.SearchPage;

public class MainTest extends TestBase {
	public static HomePage home;
	public static SearchPage search;
	public static PurchasePage purchase;
	public static CartPage cart;
	
	@BeforeMethod
	public void atTestStart() {
		home = new HomePage(driver);
		search = new SearchPage(driver);
		purchase = new PurchasePage(driver);
		cart = new CartPage(driver);
	}
	
	@Test
	public void mainTest() throws InterruptedException {
		
		// Home page
		home.removeLoginBox();
		home.search("Dell Laptop");
		
		// Search Page
		search.setRange("₹50000","₹75000");
		
		search.getPageNumbers();
		search.selectPageNumber("3");
		search.selectProduct("DELL Inspiron Intel Core i5 12th Gen 1235U");
		
//		chnage window 
		search.changeWindow(driver);
		
		// Purchase Page
		purchase.addToCart();
		purchase.clickCart();
		
		// Cart Page
		cart.clickPlaceOrder();
		
	}
}
