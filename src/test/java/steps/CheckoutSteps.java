package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.CartPage;
import pages.LoginPage;

public class CheckoutSteps {

    private final Hooks hooks;
    private CheckoutPage checkoutPage;

    public CheckoutSteps(Hooks hooks) {
        this.hooks = hooks;
    }

    @Given("user is on checkout information page")
    public void user_is_on_checkout_information_page() {
        // Login with default credentials
        LoginPage loginPage = new LoginPage(hooks.getPage());
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        // Navigate to inventory and add item to cart
        InventoryPage inventoryPage = new InventoryPage(hooks.getPage());
        inventoryPage.addBackpackToCart();

        // Navigate to checkout
        inventoryPage.openCart();
        CartPage cartPage = new CartPage(hooks.getPage());
        cartPage.clickCheckout();
        checkoutPage = new CheckoutPage(hooks.getPage());
    }

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() {
        InventoryPage inventoryPage = new InventoryPage(hooks.getPage());
        inventoryPage.openCart();
        CartPage cartPage = new CartPage(hooks.getPage());
        cartPage.clickCheckout();
        checkoutPage = new CheckoutPage(hooks.getPage());
    }

    @When("user enters first name {string} last name {string} and zip {string}")
    public void user_enters_checkout_details_parameterized(String firstName, String lastName, String zip) {
        checkoutPage = new CheckoutPage(hooks.getPage());
        checkoutPage.enterCheckoutDetails(firstName, lastName, zip);
    }

    @When("user finishes checkout")
    public void user_finishes_checkout() {
        checkoutPage = new CheckoutPage(hooks.getPage());
        checkoutPage.finishCheckout();
    }

    @Then("checkout overview page should be displayed")
    public void verify_checkout_overview_page() {
        Assert.assertTrue(
                checkoutPage.isOverviewPageVisible(),
                "Checkout overview page should be displayed"
        );
    }

    @Then("checkout should be completed successfully")
    public void verify_checkout_completed() {
        Assert.assertTrue(
                checkoutPage.isOrderCompleted(),
                "Checkout should be completed successfully"
        );
    }
}

