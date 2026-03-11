package com.automationexercise.pages;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {
	private WebDriver driver;
	WebDriverWait wait;

	public RegistrationPage (WebDriver driver) {
		this.driver = driver;
		this.wait  = new WebDriverWait(driver, Duration.ofSeconds(30)); 
	}
	
	By pass = By.id("password");
	By days = By.id("days");
	By month = By.id("months");
	By year = By.id("years");
	By firstName = By.id("first_name");
	By lastName = By.id("last_name");
	By company = By.id("company");
	By address1 = By.id("address1");
	By address2 = By.id("address2");
	By country = By.id("country");
	By state = By.id("state");
	By city = By.id("city");
	By zipcode = By.id("zipcode");
	By mobileNumber = By.id("mobile_number");
	
	By create = By.xpath("//button[@data-qa='create-account']");
	
	By contiueButton = By.cssSelector("a[data-qa='continue-button']");
	
	By confirmdelete = By.cssSelector("h2[data-qa='account-deleted'] b");
	By title = By.xpath("//div[@class='login-form']/h2[1]/b");
	By accCreated = By.cssSelector("h2[data-qa='account-created'] b");
	By newletter = By.name("newsletter");
	By sploffers = By.name("optin");
	By continueAfterAcc = By.cssSelector("a[data-qa='continue-button']");
	By titleGender1Mr = By.xpath("//input[@id='id_gender1']");
	By titleGender2Mrs = By.xpath("//input[@id='id_gender2']");
	
	
	public void selecttitle(String tit) {
		//By title = By.cssSelector("input[value="+tit+"]");
		/*if ("mr".equalsIgnoreCase(tit)) {
			wait.until(ExpectedConditions.elementToBeClickable(titleGender1Mr)).click();
        } else if ("mrs".equalsIgnoreCase(tit)) {
        	wait.until(ExpectedConditions.elementToBeClickable(titleGender2Mrs)).click();
        }*/
		//driver.findElement(title).click();
		//wait.until(ExpectedConditions.elementToBeClickable(title)).click();
		wait.until(ExpectedConditions.elementToBeClickable(titleGender1Mr)).click();
	}
	
	public void enterpassword(String password) {
		driver.findElement(pass).sendKeys(password);
	}
	
	public void selectday(String value) {
		Select dayselect = new Select(driver.findElement(days));
		dayselect.selectByValue(value);
		
	}
	
	public void selectmonth(String value) {
		Select monthselect = new Select(driver.findElement(month));
		monthselect.selectByVisibleText(value);
		
	}
	public void selectyear(String value) {
		Select yearselect = new Select(driver.findElement(year));
		yearselect.selectByVisibleText(value);
		
	}
	
	public void clicknewsletter() {
		driver.findElement(newletter).click();
	}
	public void clicksploffer() {
		driver.findElement(sploffers).click();
	}
	
	
	public void enterfirstname(String value) {
		driver.findElement(firstName).sendKeys(value);
	}
	
	public void enterlastname(String value) {
		driver.findElement(lastName).sendKeys(value);
	}
	
	public void entercompany(String value) {
		driver.findElement(company).sendKeys(value);;
	}
	
	public void enteradd1(String value) {
		driver.findElement(address1).sendKeys(value);
	}
	
	public void enteradd2(String value) {
		driver.findElement(address2).sendKeys(value);
	}
	
	public void selectcountry(String value) {
		Select count = new Select(driver.findElement(country));
		count.selectByVisibleText(value);
	}
	
	public void enterstate(String value) {
		driver.findElement(state).sendKeys(value);
	}
	
	public void entercity(String value) {
		driver.findElement(city).sendKeys(value);
	}
	
	public void entercode(String value) {
		driver.findElement(zipcode).sendKeys(value);
	}
	
	public void enternumber(String value) {
		driver.findElement(mobileNumber).sendKeys(value);
	}
	
	public void clickCreateAcc() {
		//driver.findElement(create).click();
		WebElement createb = driver.findElement(create);

		((JavascriptExecutor) driver).executeScript(
				"arguments[0].scrollIntoView({block:'center', inline:'nearest'});", createb
				);

		wait.until(ExpectedConditions.elementToBeClickable(create)).click();
	}
	
	public void clickContinue() {
		
		wait.until(ExpectedConditions.elementToBeClickable(contiueButton)).click();
	}
	
	
	
	public String assertTitle() {
		return driver.findElement(title).getText().trim();
		
	}
	
	public String assertAccountCreated() {
		return driver.findElement(accCreated).getText().trim();
		
	}
	
	public void clickafteracccreated() {
		driver.findElement(continueAfterAcc).click();
	}
	
	
	
}
