package com.qa.factory;

import org.openqa.selenium.WebDriver;

public final class DriverManager {

	private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

	private DriverManager() {
	}

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	public static void setDriver(WebDriver driver) {
		tlDriver.set(driver);
	}

	public static void unload() {
		tlDriver.remove();
	}
}
