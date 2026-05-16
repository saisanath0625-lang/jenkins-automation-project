package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    By username = By.id("username");
    By password = By.id("password");
    By loginButton = By.cssSelector("button[type='submit']");
    By flashMessage = By.id("flash");

    public void openLoginPage() {

        driver.get("https://the-internet.herokuapp.com/login");
    }

    public void enterUsername(String user) {

        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {

        driver.findElement(password).sendKeys(pass);
    }

    public void clickLoginButton() {

        driver.findElement(loginButton).click();
    }

    public String getFlashMessage() {

        return driver.findElement(flashMessage).getText();
    }

    public String getCurrentURL() {

        return driver.getCurrentUrl();
    }
}