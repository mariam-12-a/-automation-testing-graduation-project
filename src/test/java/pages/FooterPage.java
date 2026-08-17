package pages;

import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;

public class FooterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By footerLink = By.xpath(
            "//a[contains(normalize-space(),'OrangeHRM, Inc')]"
    );

    public FooterPage() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void scrollToFooter() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(footerLink)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                driver.findElement(footerLink)
        );
    }

    public boolean isOrangeHRMFooterDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(footerLink)
        ).isDisplayed();
    }

    public void clickOrangeHRMLink() {

        wait.until(
                ExpectedConditions.elementToBeClickable(footerLink)
        ).click();
    }

    public boolean isOrangeHRMUrlOpened() {

        for (String window : driver.getWindowHandles()) {

            driver.switchTo().window(window);

            if (driver.getCurrentUrl().contains("orangehrm.com")) {
                return true;
            }
        }

        return false;
    }
}