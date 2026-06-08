package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class CartPage {

    private final Page page;

    // Better: role-based locator for checkout button
    private final Locator checkoutBtn;

    // Better: scoped locator inside cart container
    private final Locator cartItems;

    public CartPage(Page page) {

        this.page = page;

        // Checkout is a button on the cart page
        checkoutBtn =
                page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Checkout"));

        cartItems =
                page.locator(".cart_item .inventory_item_name");
    }

    public boolean isItemVisible(String itemName) {
        return page.getByText(itemName).isVisible();
    }

    public void clickCheckout() {
        checkoutBtn.click();
    }
}