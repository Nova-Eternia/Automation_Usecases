package com.usecases.testing.UseCase1.testCases;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EndToEndTesting {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div[class='q7ywiQ'] span[class='b3wTlE']")));
		driver.findElement(By.cssSelector("div[class='q7ywiQ'] span[class='b3wTlE']")).click();

		wait.until(ExpectedConditions.elementToBeClickable(
				By.cssSelector("form[class='lilxh_ header-form-search'] div[class='Afujtw'] input")));
		driver.findElement(By.cssSelector("form[class='lilxh_ header-form-search'] div[class='Afujtw'] input"))
				.sendKeys("Dell Laptop");

//		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("form[class='lilxh_ header-form-search'] div[class='VCplLH mIK8ju'] button")));
		driver.findElement(By.cssSelector("div[class='VCplLH mIK8ju'] button[type='submit']")).click();

		WebElement minimumRange = driver.findElement(By.cssSelector("div[class='FrhiFV'] select[class='hbnjE2']"));
		wait.until(
				ExpectedConditions.elementToBeClickable(By.cssSelector("div[class='FrhiFV'] select[class='hbnjE2']")));
		Select select1 = new Select(minimumRange);
		select1.selectByVisibleText("₹50000");
//		Thread.sleep(2000);
		wait.until(
				ExpectedConditions.elementToBeClickable(By.cssSelector("div[class='WoGl7t'] select[class='hbnjE2']")));
		WebElement maximumRange = driver.findElement(By.cssSelector("div[class='WoGl7t'] select[class='hbnjE2']"));
		Select select2 = new Select(maximumRange);
		select2.selectByVisibleText("₹75000");

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//nav[@class='iu0OAI']//a[text()='3']")));
//		WebElement thirdPage = driver.findElement(By.xpath("//nav[@class='iu0OAI']//a[text()='3']"));
//		thirdPage.click();

		List<WebElement> pages = driver.findElements(By.xpath("//nav[@class='iu0OAI']//a[@class='i2eZXn']"));
		for (WebElement x : pages) {
			System.out.println(x.getText());
		}

		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(
				driver.findElement(By.xpath("(//div[@class='col col-7-12']//div[@class='RG5Slk'])[1]")))).click();

		// gettting the window id of the parent window and the child window
		Set<String> windows = driver.getWindowHandles();
		// getting specific ideas of parent and child.
		Iterator<String> itr = windows.iterator();
		String parentID = itr.next();
		String childID = itr.next();
		// Switch from parents to child window.
		driver.switchTo().window(childID);
		
		Thread.sleep(2000);
		WebElement payBox = driver.findElement(By.cssSelector("div[class='_1psv1zeb9 _1psv1ze0 _7dzyg20 _1psv1ze9l _1psv1ze7o _1psv1ze2u _1psv1ze53']"));
		payBox.findElement(By.cssSelector("svg[width='24'][height='24']")).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div[class='H5bs2Y'] a[class='SXucWY']")));
		driver.findElement(By.cssSelector("div[class='H5bs2Y'] a[class='SXucWY']")).click();
		
		driver.findElement(By.cssSelector("button[class='dSM5Ub JMrpad KcXDCU']")).click();


		Thread.sleep(5000);
		driver.quit();
	}

}
