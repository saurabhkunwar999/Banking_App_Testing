package com.apple.Pages;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.apple.utils.PropertyReader;
import com.apple.utils.Reports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class UserSignupPage {
	private WebDriver driver;
	private WebDriverWait wait;
	ExtentTest test;
	Properties properties;

	public UserSignupPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
		this.properties = PropertyReader.readProperty();

	}
   boolean checkSignUpPage()
   {
	   boolean actResult = false;
		String currURL = driver.getCurrentUrl();
		try {
			if (currURL.contains("singup"))
				Reports.generateReport(driver, test, Status.PASS, "Navigation to Register is successful");
			actResult = true;

		} catch (Exception e) {
			System.out.println("the signUP button is not present" + e.getMessage());

			Reports.generateReport(driver, test, Status.FAIL, "Email section and Password section are not there");

			actResult = false;

		}
		return actResult;

   }
   boolean click_UserSignUp()
   {
	   boolean actResult = false;
	   By usersignUp= By.xpath("//div[@class='user-type-section']//label[1]");
	   try {

			wait.until(ExpectedConditions.visibilityOfElementLocated(usersignUp)).click();
			Reports.generateReport(driver, test, Status.PASS, "Navigation to Register is successful");
			actResult = true;

		} catch (Exception e) {
			System.out.println("the signUP button is not present" + e.getMessage());

			Reports.generateReport(driver, test, Status.FAIL, "Email section and Password section are not there");

			actResult = false;

		}
		return actResult;
	    
   }
   boolean enterUserName()
   {
	   boolean actResult = false;
	   By usersignUp= By.xpath("//input[@id='name']");
	   try {

			wait.until(ExpectedConditions.visibilityOfElementLocated(usersignUp)).sendKeys("abc");
			Reports.generateReport(driver, test, Status.PASS, "Navigation to Register is successful");
			actResult = true;

		} catch (Exception e) {
			System.out.println("the signUP button is not present" + e.getMessage());

			Reports.generateReport(driver, test, Status.FAIL, "Email section and Password section are not there");

			actResult = false;

		}
		return actResult;
	    
	   
   }
 
}
