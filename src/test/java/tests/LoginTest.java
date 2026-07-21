package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.BaseTest;

/**
 * UI regression tests for the Sauce Demo login flow.
 * Add new @Test methods here as you cover more scenarios
 * (locked out user, empty fields, special characters, etc.)
 */
public class LoginTest extends BaseTest {

    @Test(description = "Valid user should be able to log in and land on the products page")
    public void validLoginShowsInventoryPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products",
                "Expected to land on the Products page after valid login");
        Assert.assertTrue(inventoryPage.getInventoryItemCount() > 0,
                "Expected at least one product to be listed");
    }

    @Test(description = "Invalid credentials should show an error message and stay on login page")
    public void invalidLoginShowsError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login("invalid_user", "wrong_password");

        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Expected an authentication error message for invalid credentials");
    }

    @Test(description = "Locked out user should be blocked from logging in")
    public void lockedOutUserCannotLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Expected a locked-out error message");
    }

    @Test(description = "Adding a product to the cart should update the cart badge count")
    public void addToCartUpdatesCartBadge() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addFirstItemToCart();

        Assert.assertEquals(inventoryPage.getCartCount(), "1",
                "Expected cart badge to show 1 item after adding a product");
    }
}
