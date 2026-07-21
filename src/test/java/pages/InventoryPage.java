package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

/**
 * Page Object for the product listing page shown after a successful login.
 */
public class InventoryPage {

    private final WebDriver driver;

    private final By pageTitle = By.className("title");
    private final By inventoryItems = By.className("inventory_item");
    private final By addToCartButtons = By.cssSelector("button[name*='add-to-cart']");
    private final By cartBadge = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public int getInventoryItemCount() {
        return driver.findElements(inventoryItems).size();
    }

    public void addFirstItemToCart() {
        List<org.openqa.selenium.WebElement> buttons = driver.findElements(addToCartButtons);
        if (!buttons.isEmpty()) {
            buttons.get(0).click();
        }
    }

    public String getCartCount() {
        return driver.findElement(cartBadge).getText();
    }
}
