package pages;

import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SidebarPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public SidebarPage() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By menuItem(String name) {
        return By.xpath(
                "//a[contains(@class,'oxd-main-menu-item')]"
                        + "[.//span[normalize-space()='" + name + "']]"
        );
    }

    public boolean isMenuItemDisplayed(String name) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        menuItem(name)
                )
        ).isDisplayed();
    }
}