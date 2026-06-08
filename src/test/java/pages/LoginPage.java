package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {

    private final Page page;
    // Locators (best practice)
    private final Locator username;
    private final Locator password;
    private final Locator loginBtn;

    // Optional: error message locator (useful for negative tests)
    private final Locator errorMsg;

    public LoginPage(Page page) {
        this.page = page;

        this.username = page.locator("#user-name");
        this.password = page.locator("#password");
        this.loginBtn = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
        this.errorMsg = page.locator("[data-test='error']");
    }

    // Actions
    public void open() {
        page.navigate("https://www.saucedemo.com/");
    }

    public void login(String user, String pass) {
        username.fill(user);
        password.fill(pass);
        loginBtn.click();
    }

    // Validations (very important in real frameworks)
    public boolean isErrorDisplayed() {
        return errorMsg.isVisible();
    }

    public String getErrorText() {
        return errorMsg.textContent();
    }
}