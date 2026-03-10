package com.pages;

import com.qa.factory.SelfHealingDriver;
import com.qa.factory.DriverManager;
import com.qa.util.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShopWebHomePage {

	private final WebDriver baseDriver;
	private final SelfHealingDriver shDriver;

	// Prefer config over hard-coding
	public final String url = ConfigReader.getBaseUrl();
	private final By userName = By.xpath("//input[@id='cand_email1']");
	private final By password = By.xpath("//input[@id='pass']");
	private final By signInButton = By.xpath("//input[@type='submit' and @value='Sign In']");

	public ShopWebHomePage() {
		this(DriverManager.getDriver());
	}

	public ShopWebHomePage(WebDriver driver) {
		if (driver == null) {
			throw new IllegalStateException(
					"WebDriver is null. Ensure it is initialized in Hooks before using the page.");
		}
		this.baseDriver = driver;
		this.shDriver = new SelfHealingDriver(driver);
	}

	public String getLoginPageTitle() {
		return baseDriver.getTitle();
	}

	public void open() {
		baseDriver.get(url);
	}

	public void doLogin(String un, String pwd) throws InterruptedException {
		System.out.println("Attempting login with: " + un);
		shDriver.findElement(userName).sendKeys(un);
		shDriver.findElement(password).sendKeys(pwd);
		shDriver.findElement(signInButton).click();
		Thread.sleep(5000);
	}
}