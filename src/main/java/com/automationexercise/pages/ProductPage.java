package com.automationexercise.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
	
	private WebDriver driver;
	WebDriverWait wait;
	
	public ProductPage (WebDriver driver) {
		this.driver = driver;
		this.wait  = new WebDriverWait(driver, Duration.ofSeconds(30)); 
	}
	
	
	
	By view = By.xpath("//a[@href='/product_details/1']");
	By productsearch = By.id("search_product");
	By searchbar = By.id("submit_search");
	
	
	public String productpageurl() {
		return driver.getCurrentUrl();
	}
	
	public boolean[] verifyFirstProductDetails() {
		
		boolean[] res = new boolean[6];
		res[0]=driver.findElement(By.xpath("//h2[text()='Blue Top']")).isDisplayed();
		res[1]=driver.findElement(By.xpath("//p[text()='Category: Women > Tops']")).isDisplayed();
		res[2]=driver.findElement(By.xpath("//span[text()='Rs. 500']")).isDisplayed();
		res[3]=driver.findElement(By.xpath("//p[text()=' In Stock']")).isDisplayed();
		res[4]=driver.findElement(By.xpath("//p[text()=' New']")).isDisplayed();
		res[5]=driver.findElement(By.xpath("//p[text()=' Polo']")).isDisplayed();
 
		return res;
	}

	public void viewproduct() throws InterruptedException {
		Thread.sleep(3000); 
		WebElement viewb = driver.findElement(view);

		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({block:'center', inline:'nearest'});", viewb
				);

		wait.until(ExpectedConditions.elementToBeClickable(view)).click();
	}
	
	public void search(String pro) {
		WebElement v = driver.findElement(productsearch);

		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({block:'center', inline:'nearest'});", v
				);
		wait.until(ExpectedConditions.visibilityOfElementLocated(productsearch)).sendKeys(pro);
		wait.until(ExpectedConditions.elementToBeClickable(searchbar)).click();
	}
	public String producturl() {
		return driver.getCurrentUrl();
	}
}
