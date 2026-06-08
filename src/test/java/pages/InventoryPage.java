package pages;

import com.microsoft.playwright.*;

public class InventoryPage {

    private final Page page;

    private final Locator addBackpackBtn;
    private final Locator removeBackpackBtn;
    private final Locator cartBadge;
    private final Locator cartLink;
    private final Locator menuBtn;
    private final Locator logoutBtn;

    public InventoryPage(Page page) {

        this.page = page;

        addBackpackBtn =
                page.locator("#add-to-cart-sauce-labs-backpack");

        removeBackpackBtn =
                page.locator("#remove-sauce-labs-backpack");

        cartBadge =
                page.locator(".shopping_cart_badge");

        cartLink =
                page.locator(".shopping_cart_link");

        menuBtn =
                page.locator("#react-burger-menu-btn");

        logoutBtn =
                page.locator("#logout_sidebar_link");
    }

    public void addBackpackToCart() {
        addBackpackBtn.click();
    }

    public void removeBackpack() {
        removeBackpackBtn.click();
    }

    public String getCartCount() {
        return cartBadge.textContent();
    }

    public boolean isCartBadgeVisible() {
        return cartBadge.isVisible();
    }

    public void openCart() {
        cartLink.click();
    }

    public void logout() {
        menuBtn.click();
        logoutBtn.click();
    }
}