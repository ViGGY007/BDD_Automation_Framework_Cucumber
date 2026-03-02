package bdd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.DriverManager;

public class CartPage {

    private final WebDriver driver;

    private final By cartTitle    = By.className("title");
    private final By cartItems    = By.className("cart_item");
    private final By checkoutBtn  = By.id("checkout");

    public CartPage() {
        this.driver = DriverManager.getDriver();
    }

    public boolean isLoaded() {
        return driver.findElement(cartTitle).getText().equalsIgnoreCase("Your Cart");
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}