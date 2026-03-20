package com.selenium.automation.UseCase3.testClasses;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.selenium.automation.UseCase3.base.BaseTest;
import com.selenium.automation.UseCase3.pages.CartPage;
import com.selenium.automation.UseCase3.pages.LandingPage;
import com.selenium.automation.UseCase3.pages.ProductPage;
import com.selenium.automation.UseCase3.pages.SearchPage;

public class MainTest extends BaseTest{
	public LandingPage landing;
	public SearchPage search;
	public ProductPage product;
	public CartPage cart;
	
	String validProductName = "Shoes";
	String invalidProdcutName = "dfggsdfgfdg";
	int quantity = 2;

	@BeforeClass
	public void atClassStart() {
		landing = new LandingPage(driver);
		search  = new SearchPage(driver);
		product = new ProductPage(driver);
		cart    = new CartPage(driver);
	}
	@Test(priority = 3)
	public void TC_01() {
		// Search valid Prodcut
		landing.searchProduct(validProductName);
		
		// Verify if any prodcut appear or not
		List<String> productList = search.getProductList();
		int n = productList.size();
		System.out.println("Product List : "+productList);
		System.out.println("Product List size : "+ n);
		Assert.assertTrue(n>0,"No Product Found....");
		
		// Verify Prodcut Name 
		String verifyProdcutName = search.verifyProductName();
		System.out.println("Product name at Search Page : "+verifyProdcutName);
		Assert.assertTrue(verifyProdcutName.equalsIgnoreCase(validProductName),"Prodcut is different from expected one....");
	}
	
	@Test(priority = 2)
	public void TC_02() {
		// Search Invalid Product
		landing.searchProduct(invalidProdcutName);
		
		// verify if it is actually invalid or not.
		Assert.assertTrue(search.invalidProductVerification());
	}

	@Test(priority = 1)
	public void TC_03() throws InterruptedException {
	    // Search with empty input and verify search is not triggered
	    boolean isClickable = landing.searchProduct("");
	    
	    // Assert search was NOT triggered for empty input
	    Assert.assertFalse(isClickable, "Search should not be triggered for empty input");
	}
	
	@Test(priority = 4)
	public void TC_04() {
		landing.searchProduct("formal shoes");
		Assert.fail();
	}
	
	@Test(priority = 5)
	public void TC_05() {
		Assert.fail();
	}
	
	@Test(priority = 6)
	public void TC_06() {
		search.selectFirstProduct();
		Assert.fail();
	}
	
	@Test(priority = 7)
	public void TC_07() {
		landing.searchProduct("T-shirt");
		Assert.fail();
	}
	
	@Test(priority = 8)
	public void TC_08() {
		landing.searchProduct("bicknis");
		Assert.fail();
	}
	
}
