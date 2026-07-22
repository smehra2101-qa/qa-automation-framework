package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object covering the checkout flow (info form + overview/summary step)
 * on saucedemo.com.
 */
public class CheckoutPage {

    private final WebDriver driver;

    // Cart page
    private final By checkoutButton = By.id("checkout");
    private final By removeButtonPrefix = "remove-"; // button ids look like remove-sauce-labs-backpack
    private final By cartItems = By.className("cart_item");

    // Checkout: Your Information (step one)
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");

    // Checkout: Overview (step two)
    private final By itemTotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By totalLabel = By.className("summary_total_label");
    private final By finishButton = By.id("finish");

    // Checkout: Complete
    private final By confirmationHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToCheckoutFromCart() {
        driver.findElement(checkoutButton).click();
    }

    public boolean isCheckoutButtonPresent() {
        return driver.findElements(checkoutButton).size() > 0;
    }

    public void removeItemByName(String productId) {
        driver.findElement(By.id(removeButtonPrefix + productId)).click();
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public void fillInfo(String firstName, String lastName, String postalCode) {
        if (firstName != null) driver.findElement(firstNameField).sendKeys(firstName);
        if (lastName != null) driver.findElement(lastNameField).sendKeys(lastName);
        if (postalCode != null) driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public String getItemTotal() {
        return driver.findElement(itemTotalLabel).getText();
    }

    public String getTax() {
        return driver.findElement(taxLabel).getText();
    }

    public String getTotal() {
        return driver.findElement(totalLabel).getText();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationHeader).getText();
    }
}
