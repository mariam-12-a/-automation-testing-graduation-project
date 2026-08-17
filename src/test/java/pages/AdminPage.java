package pages;

import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Admin
    private By adminMenu = By.xpath("//span[normalize-space()='Admin']");

    // User Management -> Users
    private By userManagement = By.xpath("//span[normalize-space()='User Management']");

    private By usersOption = By.xpath(
            "//a[normalize-space()='Users']"
    );

    // Add button
    private By addButton = By.xpath(
            "//button[normalize-space()='Add']"
    );

    // Add User form fields
    private By userRoleField = By.xpath(
            "//label[normalize-space()='User Role']"
    );

    private By employeeNameField = By.xpath(
            "//label[normalize-space()='Employee Name']"
    );

    private By usernameField = By.xpath(
            "//label[normalize-space()='Username']"
    );

    private By passwordField = By.xpath(
            "//label[normalize-space()='Password']"
    );


    public AdminPage() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void openUsers() {

        wait.until(
                ExpectedConditions.elementToBeClickable(adminMenu)
        ).click();

        wait.until(
                ExpectedConditions.elementToBeClickable(userManagement)
        ).click();

        wait.until(
                ExpectedConditions.elementToBeClickable(usersOption)
        ).click();

        wait.until(
                ExpectedConditions.urlContains("/admin/viewSystemUsers")
        );
    }


    public void clickAddUser() {

        wait.until(
                ExpectedConditions.elementToBeClickable(addButton)
        ).click();

        wait.until(
                ExpectedConditions.urlContains("/admin/saveSystemUser")
        );
    }


    public boolean isUserRoleDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(userRoleField)
        ).isDisplayed();
    }


    public boolean isEmployeeNameDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(employeeNameField)
        ).isDisplayed();
    }


    public boolean isUsernameDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(usernameField)
        ).isDisplayed();
    }


    public boolean isPasswordDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(passwordField)
        ).isDisplayed();
    }
}