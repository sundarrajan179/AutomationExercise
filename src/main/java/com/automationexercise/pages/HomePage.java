package com.automationexercise.pages;

import java.time.Duration;
import java.util.NoSuchElementException;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automationexercise.Utils.ExtentManager;
import com.relevantcodes.extentreports.LogStatus;



public class HomePage {
	
	private WebDriver driver;
	WebDriverWait wait;

	public HomePage (WebDriver driver) {
		this.driver = driver;
		this.wait  = new WebDriverWait(driver, Duration.ofSeconds(30)); 
	}
	
	By login = By.cssSelector("a[href='/login']");
	By home = By.cssSelector("li a[href='/']");
	By assertUserName =By.xpath("//i[@class='fa fa-user']/following-sibling::b");
	By deleteaccount = By.cssSelector("a[href='/delete_account']");
	By deletecontinue = By.cssSelector("a[data-qa='continue-button']");
	By delete = By.xpath("//h2[@data-qa='account-deleted']/b");
	By logout = By.xpath("//a[@href='/logout']");
	By contact = By.xpath("//a[@href='/contact_us']");
	By testcase = By.xpath("//a[@href='/test_cases']");
	By products = By.xpath("//a[@href='/products']");
	By subscriptionmail = By.id("susbscribe_email");
	By subscribebutton =By.id("subscribe");
	
	
	public void clicklogin() {
		driver.findElement(login).click();
	}
	
	public String asserthome() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(home));
		return driver.findElement(home).getText().trim();
	}
	
	public String assertHomePage() {
		try {

			WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(assertUserName));
			return el.getText().trim();

		}

		catch ( NoSuchElementException e) {
            ExtentManager.getTest().log(LogStatus.FAIL,
                "Username element not visible/found. Reason: " + e.getMessage());
            return null; // allow test to decide what to do
        }

	}
	
	public void clickdeleteacc() {
		driver.findElement(deleteaccount).click();
	}
	public String assertDeletion() {
		return driver.findElement(delete).getText().trim();
		
	}
	
	public void continuedelete() {
		driver.findElement(deletecontinue).click();
	}
	
	public void clicklogout() {
		driver.findElement(logout).click();
	}
	public void clickcontactus() {
		driver.findElement(contact).click();
	}
	
	public void testcalseclick() {
		driver.findElement(testcase).click();
	}
	
	public void clickproducts() {
		driver.findElement(products).click();
	}
	
	public void subscriptionmail(String mail) {
		WebElement sm = driver.findElement(subscriptionmail);

		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({block:'center', inline:'nearest'});", sm
				);
		wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionmail)).sendKeys(mail);
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(subscribebutton)).click();
	}
}
