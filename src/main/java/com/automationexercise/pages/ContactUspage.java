package com.automationexercise.pages;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUspage {
	WebDriver driver;
	WebDriverWait wait;
	
	By verifytext = By.xpath("//div[@class='contact-form']/h2[@class='title text-center']");
	
	By name = By.name("name");
	By email = By.name("email");
	By subject = By.name("subject");
	By message = By.name("message");
	
	By submit = By.name("submit");
	By pageverify = By.xpath("//h2[@class='title text-center']/b");
	By successmsg = By.xpath("//div[@class='status alert alert-success']");
	By home = By.xpath("//a[@class='btn btn-success']/span");
	
	public ContactUspage(WebDriver driver) {
		this.driver = driver;
		this.wait  = new WebDriverWait(driver, Duration.ofSeconds(30)); 
	}
	
	public void enterdetails(String namet, String emailt, String subjectt, String messaget) {
		driver.findElement(name).sendKeys(namet);
		driver.findElement(email).sendKeys(emailt);
		driver.findElement(subject).sendKeys(subjectt);
		driver.findElement(message).sendKeys(messaget);
	}
	
	public void submitbutton() {
		driver.findElement(submit).click();
	}
	
	public String contactpagetext() {
		return driver.findElement(verifytext).getText().trim();
	}
	public String testpageverify() {
		return driver.findElement(pageverify).getText().trim();
	}

	public void clickOkOnPopup() {
   
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
	}
	
	public String successMessage() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(successmsg));
		return driver.findElement(successmsg).getText().trim();
		
	}
	
	public void clickhomebutton() {
		wait.until(ExpectedConditions.elementToBeClickable(home)).click();
	}
	public void closeGoogleAdIfPresent() {
	    try {
	        

	        // Most common close button for vignette ads
	        By close1 = By.cssSelector("div[role='button'][aria-label='Close']");
	        By close2 = By.xpath("//div[contains(@class,'close')]");
	        By close3 = By.xpath("//span[text()='Close']");
	        By close4 = By.xpath("//img[contains(@src,'close')]");
	        By close5 = By.cssSelector("#dismiss-button");

	        List<By> buttons = Arrays.asList(close1, close2, close3, close4, close5);

	        for (By btn : buttons) {
	            List<WebElement> found = driver.findElements(btn);
	            if (!found.isEmpty()) {
	                WebElement el = wait.until(ExpectedConditions.elementToBeClickable(btn));
	                el.click();
	                Thread.sleep(500);
	                return;
	            }
	        }
	    } catch (Exception ignored) {
	    }
	}

}
