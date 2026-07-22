package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.BaseTest;

/**
 * Checkout flow tests.
 *
 * These scenarios originated from an AI-assisted test design pass
 * (see /ai-augmented-testing/ai-generated-draft.md), then were reviewed,
 * corrected, and extended based on actual app behavior
 * (see /ai-augmented-testing/review-notes.md) before being implemented here.
 */
public class CheckoutTest extends BaseTest {

    @BeforeMethod
    public void loginAndAddItemToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addFirstItemToCart();
        driver.get("https://www.saucedemo.com/cart.html");
    }

    @Test(description = "Checkout should succeed when all required fields are filled")
    public void checkoutSucceedsWithValidInfo() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.goToCheckoutFromCart();
        checkout.fillInfo("John", "Doe", "12345");
        checkout.clickContinue();
        checkout.clickFinish();

        Assert.assertEquals(checkout.getConfirmationMessage(), "Thank you for your order!",
                "Expected order confirmation message after successful checkout");
    }

    @Test(description = "Checkout should show an error when First Name is missing (AI draft #6)")
    public void checkoutFailsWithoutFirstName() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.goToCheckoutFromCart();
        checkout.fillInfo(null, "Doe", "12345");
        checkout.clickContinue();

        Assert.assertTrue(checkout.getErrorMessage().contains("First Name is required"),
                "Expected a First Name required error");
    }

    @Test(description = "Checkout should show an error when Last Name is missing (AI draft #7)")
    public void checkoutFailsWithoutLastName() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.goToCheckoutFromCart();
        checkout.fillInfo("John", null, "12345");
        checkout.clickContinue();

        Assert.assertTrue(checkout.getErrorMessage().contains("Last Name is required"),
                "Expected a Last Name required error");
    }

    @Test(description = "Checkout should show an error when Postal Code is missing (AI draft #8)")
    public void checkoutFailsWithoutPostalCode() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.goToCheckoutFromCart();
        checkout.fillInfo("John", "Doe", null);
        checkout.clickContinue();

        Assert.assertTrue(checkout.getErrorMessage().contains("Postal Code is required"),
                "Expected a Postal Code required error");
    }

    @Test(description = "Corrected from AI draft #9: with all fields empty, only the FIRST "
            + "field's error is shown (not a combined message) - verified actual app behavior "
            + "differs from the AI's original assumption, see review-notes.md")
    public void checkoutWithAllFieldsEmptyShowsFirstFieldError() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.goToCheckoutFromCart();
        checkout.clickContinue();

        Assert.assertTrue(checkout.getErrorMessage().contains("First Name is required"),
                "Expected only the First Name error to show first, matching real app behavior");
    }

    @Test(description = "Order summary total should equal item total plus tax (AI draft #13)")
    public void orderSummaryTotalIsCorrect() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.goToCheckoutFromCart();
        checkout.fillInfo("John", "Doe", "12345");
        checkout.clickContinue();

        double itemTotal = parseDollarAmount(checkout.getItemTotal());
        double tax = parseDollarAmount(checkout.getTax());
        double total = parseDollarAmount(checkout.getTotal());

        Assert.assertEquals(total, itemTotal + tax, 0.01,
                "Expected total to equal item total + tax");
    }

    @Test(description = "Cancelling checkout should return the user to the cart page (AI draft #15)")
    public void cancelCheckoutReturnsToCart() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.goToCheckoutFromCart();
        checkout.clickCancel();

        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"),
                "Expected to be returned to the cart page after cancelling checkout");
    }

    @Test(description = "ADDED after AI review (not in original draft): removing an item from "
            + "the cart before starting checkout should leave zero items in cart")
    public void removingOnlyItemLeavesCartEmpty() {
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.removeItemByName("sauce-labs-backpack");

        Assert.assertEquals(checkout.getCartItemCount(), 0,
                "Expected cart to be empty after removing the only item");
    }

    private double parseDollarAmount(String label) {
        // e.g. "Item total: $29.99" -> 29.99
        String numeric = label.replaceAll("[^0-9.]", "");
        return Double.parseDouble(numeric);
    }
}
