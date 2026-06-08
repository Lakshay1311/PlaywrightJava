package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class CheckoutPage {

    private final Page page;

    // Using label-based locators (more user-facing)
    private final Locator firstName;
    private final Locator lastName;
    private final Locator postalCode;

    // Role-based button locator
    private final Locator continueBtn;

    // Final confirmation page locator (important improvement)
    private final Locator overviewTitle;
    private final Locator finishBtn;
    private final Locator orderConfirmation;

    public CheckoutPage(Page page) {

        this.page = page;

        firstName =
                page.getByPlaceholder("First Name");

        lastName =
                page.getByPlaceholder("Last Name");

        postalCode =
                page.getByPlaceholder("Zip/Postal Code");

        continueBtn =
                page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Continue"));

        overviewTitle =
                page.getByText("Checkout: Overview");

        finishBtn =
                page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Finish"));

        orderConfirmation =
                page.getByText("Thank you for your order");
    }

    public void enterCheckoutDetails(
            String fName,
            String lName,
            String zip) {

        firstName.fill(fName);
        lastName.fill(lName);
        postalCode.fill(zip);

        continueBtn.click();
    }

    public boolean isOverviewPageVisible() {
        return overviewTitle.isVisible();
    }

    public void finishCheckout() {
        finishBtn.click();
    }

    public boolean isOrderCompleted() {
        return orderConfirmation.isVisible();
    }
}