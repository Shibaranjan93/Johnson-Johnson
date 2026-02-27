package com.qa.factory;

import java.time.Duration;
import java.util.NoSuchElementException;

import com.qa.util.ConfigReader;
import com.qa.util.XPathUtils;

import healer.OpenAIHealer;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelfHealingDriver {

	private final WebDriver driver;
	private final boolean healingEnabled;
	private final OpenAIHealer healer;
	private final WebDriverWait wait;

	public SelfHealingDriver(WebDriver driver) {
		if (driver == null) {
			throw new IllegalArgumentException("WebDriver cannot be null");
		}
		this.driver = driver;
		this.healingEnabled = ConfigReader.isHealingEnabled();
		this.healer = new OpenAIHealer(ConfigReader.getOpenAIKey());
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getWaitTimeoutSeconds()));
	}

	public WebElement findElement(By locator) {
		try {
			return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		} catch (TimeoutException | NoSuchElementException e) {
			if (!healingEnabled)
				throw e;

			if (!locator.toString().startsWith("By.xpath:")) {
				System.out.println("Skipping AI healing (non-XPath): " + locator);
				throw e;
			}

			System.out.println("⚠ Broken XPath detected: " + locator);
			String brokenXpath = XPathUtils.extractXPath(locator);
			String pageSource = driver.getPageSource();
			By healed = healer.heal(brokenXpath, pageSource);

			return wait.until(ExpectedConditions.presenceOfElementLocated(healed));
		}
	}
}