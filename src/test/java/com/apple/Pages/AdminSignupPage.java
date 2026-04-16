package com.apple.Pages;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.apple.utils.PropertyReader;
import com.aventstack.extentreports.ExtentTest;

public class AdminSignupPage {
	private WebDriver driver;
	private WebDriverWait wait;
	ExtentTest test;
	Properties properties;

	public AdminSignupPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
		this.properties = PropertyReader.readProperty();

	}


}
