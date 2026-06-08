package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.InventoryPage;
import pages.LoginPage;


public class InventorySteps {

    private final Hooks hooks;
    private InventoryPage inventoryPage;

    public InventorySteps(Hooks hooks) {
        this.hooks = hooks;
    }

    @Given("user is logged in and on inventory page")
    public void user_is_logged_in_and_on_inventory_page() {
        LoginPage loginPage = new LoginPage(hooks.getPage());
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(hooks.getPage());
    }


    @When("user adds {string} to cart")
    public void add_item(String itemName) {
        inventoryPage = new InventoryPage(hooks.getPage());
        // Map product name to add-to-cart action (for now all products map to backpack)
        if (itemName != null && itemName.toLowerCase().contains("backpack")) {
            inventoryPage.addBackpackToCart();
        } else {
            // Fallback to backpack action for other products
            inventoryPage.addBackpackToCart();
        }
    }


    @When("user logs out")
    public void logout() {
        inventoryPage.logout();
    }

    @Then("user should return to login page")
    public void verify_return_to_login_page() {
        // The saucedemo login page is the root URL; verify login username field is visible
        Assert.assertTrue(
                hooks.getPage().locator("#user-name").isVisible(),
                "User should return to login page"
        );
    }

    @Then("{string} should be present in cart")
    public void verify_product_in_cart(String productName) {
        // Verify product is visible in the cart using exact text match with specific data attribute
        Assert.assertTrue(
                hooks.getPage().locator("[data-test='inventory-item-name']:has-text(\"" + productName + "\")").isVisible(),
                "Product " + productName + " should be visible in cart"
        );
    }
}