package pages;

import base.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final Logger logger =
            LogManager.getLogger(LoginPage.class);

    // Locators
    private By usernameField =
            By.name("username");

    private By passwordField =
            By.name("password");

    private By loginButton =
            By.xpath("//button[@type='submit']");

    public LoginPage() {

        driver = DriverManager.getDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    public void enterUsername(String username) {

        logger.info("Entering username");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameField
                )
        ).clear();

        driver.findElement(usernameField)
                .sendKeys(username);
    }

    public void enterPassword(String password) {

        logger.info("Entering password");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        passwordField
                )
        ).clear();

        driver.findElement(passwordField)
                .sendKeys(password);
    }

    public void clickLogin() {

        logger.info("Clicking Login button");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        loginButton
                )
        ).click();

        logger.info("Login button clicked successfully");
    }
    public boolean isInvalidCredentialsDisplayed() {

        By invalidCredentialsMessage =
                By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        invalidCredentialsMessage
                )
        ).isDisplayed();
    }


    public int getRequiredMessagesCount() {

        By requiredMessages =
                By.xpath("//span[contains(@class,'oxd-input-field-error-message')]");

        return driver.findElements(requiredMessages).size();
    }
}