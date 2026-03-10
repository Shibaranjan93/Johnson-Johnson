package stepDefinitions;

import java.awt.AWTException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.pages.ShopWebHomePage;
import com.qa.factory.DriverManager;
import com.qa.factory.SelfHealingDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class ShopWebHomeSteps {

    private ShopWebHomePage homepage;
    private static String title;

    @Before(order = 2) // ensure this runs after ApplicationHooks @Before(order=0..1)
    public void initPage() {
        if (DriverManager.getDriver() == null) {
            throw new IllegalStateException("WebDriver is not initialized before step hook.");
        }
        homepage = new ShopWebHomePage(DriverManager.getDriver());
    }

    @Given("User is on login Page")
    public void user_is_on_login_page(DataTable dataTable) throws InterruptedException {
        homepage.open();
        List<Map<String, String>> credList = dataTable.asMaps(String.class, String.class);
        String userName = credList.get(0).get("username");
        String password = credList.get(0).get("password");
        homepage.doLogin(userName, password);
    }


	@Given("User is on Shop Web page")
	public void user_is_on_shop_web_page() {
		homepage.getLoginPageTitle();
	}

	@When("User gets the title of the page")
	public void user_gets_the_title_of_the_page() {
		title = homepage.getLoginPageTitle();
		System.out.println("login page title is: " + title);

	}

	@When("page title should be {string}")
	public void page_title_should_be(String expectedTitleName) {
		Assert.assertTrue(title.contains(expectedTitleName));

	}

}
