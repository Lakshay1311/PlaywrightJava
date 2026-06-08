package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {

    private final Hooks hooks;
    private LoginPage loginPage;

    public LoginSteps(Hooks hooks) {
        this.hooks = hooks;
    }

    @Given("user is on login page")
    public void open_login_page() {
        loginPage = new LoginPage(hooks.getPage());
        loginPage.open();
    }


    @When("user logs in with username {string} and password {string}")
    public void login_with_credentials(String username, String password) {
        loginPage = new LoginPage(hooks.getPage());
        loginPage.login(username, password);
    }

    @Then("login result should be {string}")
    public void verify_login_result(String expectedResult) {
        if ("success".equals(expectedResult)) {
            Assert.assertTrue(
                    hooks.getPage().url().contains("inventory"),
                    "Expected inventory page after successful login"
            );
        } else if ("error".equals(expectedResult) || "error_locked".equals(expectedResult)) {
            Assert.assertTrue(
                    loginPage.getErrorText().length() > 0,
                    "Expected error message"
            );
        }
    }
}
