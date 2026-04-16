package com.apple.Pages;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.apple.utils.PropertyReader;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.apple.utils.Reports;

public class HomePage {
	private WebDriver driver;
	private WebDriverWait wait;
	ExtentTest test;
	Properties properties;

	public HomePage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
		this.properties = PropertyReader.readProperty();

	}

	public boolean validdURL() {
		boolean actResult = false;
		String currURL = driver.getCurrentUrl();
		String acctualURL = properties.getProperty("URL");

		if (currURL.equals(acctualURL)) {
			actResult = true;
			Reports.generateReport(driver, test, Status.PASS, "Urbanladder is launched Successful");
		} else {
			actResult = false;
			Reports.generateReport(driver, test, Status.FAIL, "Urbanladder is launched failure");
		}
		return actResult;
	}

	public boolean Aboutbuuton() {
		boolean actResult = false;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By about = By.xpath(
				"//ul[@class='nav__links nav__links--mobile']//a[@class='nav__link'][normalize-space()='About']");
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(about)).click();
			Reports.generateReport(driver, test, Status.PASS, "Navigation to Register is successful");
			actResult = true;

		} catch (Exception e) {
			System.out.println("the about button is not present " + e.getMessage());

			Reports.generateReport(driver, test, Status.FAIL, "Email section and Password section are not there");

			actResult = false;

		}
		return actResult;
	}

	public boolean SignUPButton() {
		boolean actResult = false;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By about = By.xpath("//span[normalize-space()='Create Account']");
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(about)).click();
			Reports.generateReport(driver, test, Status.PASS, "Navigation to Register is successful");
			actResult = true;

		} catch (Exception e) {
			System.out.println("the signUP button is not present" + e.getMessage());

			Reports.generateReport(driver, test, Status.FAIL, "Email section and Password section are not there");

			actResult = false;

		}
		return actResult;
	}

	public boolean SignInButton() {
		boolean actResult = false;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By about = By.xpath("//a[@class='hero__cta-primary']");
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(about)).click();
			Reports.generateReport(driver, test, Status.PASS, "Navigation to Register is successful");
			actResult = true;

		} catch (Exception e) {
			System.out.println("the signIn button is not present" + e.getMessage());

			Reports.generateReport(driver, test, Status.FAIL, "Email section and Password section are not there");

			actResult = false;

		}
		return actResult;
	}

}
