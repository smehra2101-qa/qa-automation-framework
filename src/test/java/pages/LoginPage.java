package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for the Sauce Demo login page: https://www.saucedemo.com
 * Add new locators/methods here as the page grows - tests should never
 * contain raw By.id(...) calls directly.
 */
public class LoginPage {

    private final WebDriver driver;

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goTo() {
        driver.get("https://www.saucedemo.com");
    }

    public void login(String username, String password) {
        WebElement user = driver.findElement(usernameField);
        WebElement pass = driver.findElement(passwordField);
        user.clear();
        user.sendKeys(username);
        pass.clear();
        pass.sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public boolean isLoginButtonDisplayed() {
        return driver.findElement(loginButton).isDisplayed();
    }
}
