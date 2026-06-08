package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.CartPage;

public class CartSteps {

    private final Hooks hooks;
    private CartPage cartPage;

    public CartSteps(Hooks hooks) {
        this.hooks = hooks;
    }

    // CartSteps is currently not used in parameterized feature file
    // Kept for potential future use
}

