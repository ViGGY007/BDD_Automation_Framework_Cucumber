package bdd.pages;

import utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {

    private final WebDriver driver;

    private final By pageTitle      = By.className("title");
    private final By addToCartBtn   = By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");
    private final By cartBadge      = By.className("shopping_cart_badge");
    private final By cartIcon       = By.className("shopping_cart_link");

    public InventoryPage() {
        this.driver = DriverManager.getDriver();
    }

    public boolean isLoaded() {
        return driver.findElement(pageTitle).getText().equalsIgnoreCase("Products");
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public void addBackpackToCart() {
        driver.findElement(addToCartBtn).click();
    }

    public String getCartCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
}