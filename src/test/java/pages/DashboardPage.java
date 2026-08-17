package pages;

import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locator
    private By dashboardHeader =
            By.xpath("//h6[normalize-space()='Dashboard']");

    // Constructor
    public DashboardPage() {

        driver = DriverManager.getDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }

    // Verify Dashboard header
    public boolean isDashboardDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(dashboardHeader)
        ).isDisplayed();
    }

    // Get current URL
    public String getCurrentUrl() {

        return driver.getCurrentUrl();
    }
}
