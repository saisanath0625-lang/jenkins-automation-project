package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    LoginPage loginPage =
            new LoginPage(DriverFactory.getDriver());

    @Given("user launches browser")
    public void user_launches_browser() {

        System.out.println("Browser launched");
    }

    @And("user navigates to login page")
    public void user_navigates_to_login_page() {

        loginPage.openLoginPage();
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {

        loginPage.enterUsername(username);
    }

    @And("user enters password {string}")
    public void user_enters_password(String password) {

        loginPage.enterPassword(password);
    }

    @And("user clicks login button")
    public void user_clicks_login_button() {

        loginPage.clickLoginButton();
    }

    @Then("user should navigate to secure area")
    public void user_should_navigate_to_secure_area() {

        Assert.assertTrue(
                loginPage.getCurrentURL().contains("/secure")
        );
    }

    @And("success message should display")
    public void success_message_should_display() {

        Assert.assertTrue(
                loginPage.getFlashMessage()
                        .contains("You logged into a secure area!")
        );
    }

    @Then("error message {string} should display")
    public void error_message_should_display(String expectedMessage) {

        Assert.assertTrue(
                loginPage.getFlashMessage()
                        .contains(expectedMessage)
        );
    }
}