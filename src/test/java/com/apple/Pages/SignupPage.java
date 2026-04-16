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

public class SignupPage {
	private WebDriver driver;
	private WebDriverWait wait;
	ExtentTest test;
	Properties properties;

	public SignupPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
		this.properties = PropertyReader.readProperty();

	}

	boolean signupButton() {
		boolean actResult = false;
		By signup=By.xpath("//a[@class='nav__link nav__link--signup']");

		try {

			wait.until(ExpectedConditions.visibilityOfElementLocated(signup)).click();
			Reports.generateReport(driver, test, Status.PASS, "Navigation to Register is successful");
			actResult = true;

		} catch (Exception e) {
			System.out.println("the signUP button is not present" + e.getMessage());

			Reports.generateReport(driver, test, Status.FAIL, "Email section and Password section are not there");

			actResult = false;

		}
		return actResult;

	}

	boolean signupPage() {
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
}
