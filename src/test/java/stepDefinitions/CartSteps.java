package stepDefinitions;

import bdd.pages.CartPage;
import bdd.pages.InventoryPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class CartSteps {

    private final InventoryPage inventoryPage = new InventoryPage();
    private final CartPage cartPage = new CartPage();

    @When("the user adds the backpack to the cart")
    public void theUserAddsBackpackToCart() {
        inventoryPage.addBackpackToCart();
    }

    @Then("the cart badge should show {string}")
    public void theCartBadgeShouldShow(String expectedCount) {
        Assert.assertEquals(inventoryPage.getCartCount(), expectedCount,
                "Cart badge count mismatch");
    }

    @When("the user navigates to the cart")
    public void theUserNavigatesToTheCart() {
        inventoryPage.goToCart();
    }

    @Then("the cart should contain {int} item(s)")
    public void theCartShouldContainItems(int expectedCount) {
        Assert.assertTrue(cartPage.isLoaded(), "Cart page did not load");
        Assert.assertEquals(cartPage.getCartItemCount(), expectedCount,
                "Cart item count mismatch");
    }
}
