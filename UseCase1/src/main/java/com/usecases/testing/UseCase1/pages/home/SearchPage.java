package com.usecases.testing.UseCase1.pages.home;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.util.Assert;

public class SearchPage {

	WebDriver driver;
	WebDriverWait wait;

	public SearchPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="div[class='Vba09Z'] span[class='_Omnvo'] span")
	WebElement searchedItem;

	@FindBy(css = "div[class='FrhiFV'] select[class='hbnjE2']")
	WebElement min_range;

	@FindBy(css = "div[class='WoGl7t'] select[class='hbnjE2']")
	WebElement max_range;

	// After Search
	@FindBy(css = "nav[class='iu0OAI'] a[class='i2eZXn']")
	List<WebElement> pageNumberList;

	public boolean verifySearch(String productName) {
		wait.until(ExpectedConditions.visibilityOf(searchedItem));
		boolean isTrue = searchedItem.getText().equalsIgnoreCase("Dell Laptop");
		return isTrue;
	}
	
	public void setRange(String minimum, String maximum) throws InterruptedException {

		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(min_range));
		Select select1 = new Select(min_range);
		select1.selectByVisibleText(minimum);

		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(max_range));
		Select select2 = new Select(max_range);
		select2.selectByVisibleText(maximum);
	}
	
	public boolean verifyRange(String min, String max) {
		WebElement filter = driver.findElement(By.cssSelector("div[class='qblyPL'] div[class='cGqwIW']"));
		wait.until(ExpectedConditions.visibilityOfAllElements(filter));
		boolean istrue = filter.getText().contains(min) && filter.getText().contains(max);
		return istrue;
	}

	public void getPageNumbers() {
		List<String> pageList = pageNumberList.stream().map(x -> x.getText()).collect(Collectors.toList());
		System.out.println(pageList);
	}

	public void selectPageNumber(String pageNo) throws InterruptedException {
		Thread.sleep(2000);
		for (WebElement x : pageNumberList) {
			if (x.getText().contains(pageNo)) {
				x.click();
			}
		}
	}

	public List<WebElement> getProductList() throws InterruptedException {
		Thread.sleep(2000);
		List<WebElement> productList = driver.findElements(By.cssSelector("div[class='jIjQ8S']"));
		System.out.println(" ------------------ Product List -------------------- ");
		productList.stream()
				.map(x -> x
						.findElement(By.cssSelector("div[class='jIjQ8S'] div[class='ZFwe0M row'] div[class='RG5Slk']"))
						.getText())
				.forEach(x -> System.out.println(x));
		return productList;
	}

	public void selectProduct(String productName) throws InterruptedException {
		List<WebElement> productList = getProductList();
		WebElement product = productList.stream().filter(x -> x.findElement(By.cssSelector("div[class='RG5Slk']")).getText()
				.contains(productName)).findFirst().orElse(null);
		product.click();
	}
	
	public void selectFirstProduct() throws InterruptedException {
		List<WebElement> productList = getProductList();
		productList.get(0).findElement(By.cssSelector("div[class='RG5Slk']")).click();;
	}
	
	public void changeWindow(WebDriver driver) {
		Set <String> windowIDs = driver.getWindowHandles();
		
		Iterator<String>itr =  windowIDs.iterator();
		String parentId = itr.next();
		String childId = itr.next();
		
		driver.switchTo().window(childId);
	}

}
