package com.qa.util;

import org.openqa.selenium.WebDriver;

public class windowsHelper {

	private WebDriver driver;

	public windowsHelper(WebDriver driver) {
		this.driver = driver;
	}

	public boolean switchToWindowByIndex(int index) {

		int i = 0;
		for (String handle : driver.getWindowHandles()) {
			if (i++ == index) {
				driver.switchTo().window(handle);
				return true;
			}
		}
		return false;
	}

}
