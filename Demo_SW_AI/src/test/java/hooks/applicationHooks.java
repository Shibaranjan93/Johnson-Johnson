package hooks;

import com.qa.factory.DriverManager;
import com.qa.util.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class applicationHooks {

	@Before(order = 0)
	public void setUpDriver() {
		// You can rely on Selenium Manager (Selenium >= 4.6) or WebDriverManager below
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		DriverManager.setDriver(driver);
	}

	@Before(order = 1)
	public void navigateToBaseUrl() {
		String baseUrl = ConfigReader.getBaseUrl();
		DriverManager.getDriver().get(baseUrl);
	}

	@After(order = 1)
	public void attachScreenshotIfFailed(Scenario scenario) {
		if (scenario.isFailed()) {
			try {
				byte[] bytes = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
				String screenshotName = scenario.getName().replaceAll("\\s+", "_");
				scenario.attach(bytes, "image/png", screenshotName);
			} catch (Exception ignored) {
			}
		}
	}

	@After(order = 0)
	public void tearDown() {
		WebDriver driver = DriverManager.getDriver();
		if (driver != null) {
			driver.quit();
		}
		DriverManager.unload();
	}
}