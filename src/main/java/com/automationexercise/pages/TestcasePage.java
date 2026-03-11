package com.automationexercise.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestcasePage {
	WebDriver driver;
	WebDriverWait wait;
	
	public TestcasePage(WebDriver driver) {
		this.driver = driver;
		this.wait  = new WebDriverWait(driver, Duration.ofSeconds(30)); 
	}
	
	By pageverify = By.xpath("//h2[@class='title text-center']/b");
	
	public String testpageverify() {
		return driver.findElement(pageverify).getText().trim();
	}
}
