package bdd.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;
    private static final Logger logger = LogManager.getLogger(LoginPage.class);
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By errorMessage  = By.cssSelector("[data-test='error']");

    public void navigateTo(String url) {
        driver.get(url);
    }

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Actions
    public void enterUsername(String user) {
        logger.info("Entering username");
        waitUtils.waitForVisibility(usernameField).sendKeys(user);
    }

    public void enterPassword(String pass) {
        logger.info("Entering Password");
        waitUtils.waitForVisibility(passwordField).sendKeys(pass);
    }

    public void clickLogin() {
        logger.info("Clicking login button");
        waitUtils.waitForClickable(loginBtn).click();
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(errorMessage).isEmpty();
    }
}
