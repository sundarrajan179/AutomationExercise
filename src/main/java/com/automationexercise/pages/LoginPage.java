package com.automationexercise.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LoginPage {

	private WebDriver driver;
	WebDriverWait wait;

	public LoginPage (WebDriver driver) {
		this.driver = driver;
		this.wait  = new WebDriverWait(driver, Duration.ofSeconds(30)); 
	}
	By name = By.name("name");
	By email =By.xpath("//input[@data-qa='signup-email']");
	By signinbutton = By.xpath("//button[@data-qa='signup-button']");
	By signuptext = By.cssSelector("div[class='signup-form'] h2");
	By logintext = By.cssSelector("div[class='login-form'] h2");
	By loginbutton = By.cssSelector("button[data-qa='login-button']");
	By username = By.cssSelector("input[data-qa='login-email']");
	By password = By.cssSelector("input[data-qa='login-password']");
	By lofinfailedtext = By.xpath("//input[@name='password']/following-sibling::p");
	By existingemail = By.xpath("//input[@name='form_type']/following-sibling::p");
	
	
	public void entername(String uname) {
		driver.findElement(name).sendKeys(uname);
		
	}
	
	public void enteremail(String mail) {
		driver.findElement(email).sendKeys(mail);
	}
	
	public void cliksignin() {
		wait.until(ExpectedConditions.elementToBeClickable(signinbutton)).click();
	}
	
	public String assertSignupText() {
		return driver.findElement(signuptext).getText().trim();
	}
	
	public String logintext() {
		return driver.findElement(logintext).getText().trim();
	}
	
	public void clicklogin() {
		wait.until(ExpectedConditions.elementToBeClickable(loginbutton)).click();
	}
	
	public void enterusername(String name,String pass) {
		driver.findElement(username).sendKeys(name);
		driver.findElement(password).sendKeys(pass);
	}
	
	public String errortext() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(lofinfailedtext));
		return driver.findElement(lofinfailedtext).getText().trim();
	}
	
	public String existingemail() {
		
		//return driver.findElement(existingemail).getText().trim();
		wait.until(ExpectedConditions.visibilityOfElementLocated(existingemail));
		return driver.findElement(existingemail).getText().trim();
	}
}
		
		
