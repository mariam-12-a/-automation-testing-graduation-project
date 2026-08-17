package pages;

import base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PIMPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // =========================
    // PIM Menu
    // =========================

    private By pimMenu =
            By.xpath("//a[contains(@class,'oxd-main-menu-item') and .//*[normalize-space()='PIM']]");

    // Employee List
    private By employeeList =
            By.xpath("//a[normalize-space()='Employee List']");

    // Add Employee
    private By addEmployee =
            By.xpath("//a[normalize-space()='Add Employee']");

    // Employee Name
    private By employeeName =
            By.xpath("(//label[normalize-space()='Employee Name']/following::input)[1]");

    // Search button
    private By searchButton =
            By.xpath("//button[normalize-space()='Search']");

    // No Records Found
    private By noRecords =
            By.xpath("//*[normalize-space()='No Records Found']");

    // First Name
    private By firstName =
            By.name("firstName");

    // Last Name
    private By lastName =
            By.name("lastName");

    // Save button
    private By saveButton =
            By.xpath("//button[normalize-space()='Save']");

    // Personal Details
    private By personalDetails =
            By.xpath("//h6[normalize-space()='Personal Details']");


    // =========================
    // Constructor
    // =========================

    public PIMPage() {

        driver = DriverManager.getDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );
    }


    // =========================
    // Open Employee List
    // =========================

    public void openEmployeeList() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(pimMenu)
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(pimMenu)
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(employeeList)
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(employeeList)
        ).click();

        wait.until(
                ExpectedConditions.urlContains("/pim/viewEmployeeList")
        );
    }


    // =========================
    // Open Add Employee
    // =========================

    public void openAddEmployee() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(pimMenu)
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(pimMenu)
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(addEmployee)
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(addEmployee)
        ).click();

        wait.until(
                ExpectedConditions.urlContains("/pim/addEmployee")
        );
    }


    // =========================
    // Add Employee Fields
    // =========================

    public boolean areAddEmployeeFieldsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstName)
        ).isDisplayed()

                &&

                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(lastName)
                ).isDisplayed();
    }


    // =========================
    // Save
    // =========================

    public void clickSave() {

        By formLoader =
                By.cssSelector(".oxd-form-loader");

        try {

            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(formLoader)
            );

        } catch (Exception ignored) {
        }

        wait.until(
                ExpectedConditions.elementToBeClickable(saveButton)
        ).click();
    }


    // =========================
    // Required Validation
    // =========================

    public boolean areFirstNameAndLastNameRequired() {

        By firstNameRequired = By.xpath(
                "//input[@name='firstName']" +
                        "/ancestor::div[contains(@class,'oxd-input-group')]" +
                        "//span[contains(@class,'oxd-input-field-error-message') and normalize-space()='Required']"
        );

        By lastNameRequired = By.xpath(
                "//input[@name='lastName']" +
                        "/ancestor::div[contains(@class,'oxd-input-group')]" +
                        "//span[contains(@class,'oxd-input-field-error-message') and normalize-space()='Required']"
        );

        boolean firstNameError = wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstNameRequired)
        ).isDisplayed();

        boolean lastNameError = wait.until(
                ExpectedConditions.visibilityOfElementLocated(lastNameRequired)
        ).isDisplayed();

        return firstNameError && lastNameError;
    }


    // =========================
    // Enter First Name
    // =========================

    public void enterFirstName(String firstNameValue) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstName)
        ).sendKeys(firstNameValue);
    }


    // =========================
    // Enter Last Name
    // =========================

    public void enterLastName(String lastNameValue) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(lastName)
        ).sendKeys(lastNameValue);
    }


    // =========================
    // Personal Details
    // =========================

    public boolean isPersonalDetailsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(personalDetails)
        ).isDisplayed();
    }


    // =========================
    // Search Employee
    // =========================

    public void searchEmployee(String name) {

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(employeeName)
        );

        input.clear();

        input.sendKeys(name);


        // Autocomplete suggestion
        By suggestion = By.xpath(
                "//div[contains(@class,'oxd-autocomplete-option')]"
        );

        try {

            WebDriverWait shortWait =
                    new WebDriverWait(
                            driver,
                            Duration.ofSeconds(5)
                    );

            WebElement option = shortWait.until(
                    ExpectedConditions.elementToBeClickable(suggestion)
            );

            System.out.println(
                    "Suggestion found: " + option.getText()
            );

            option.click();

        } catch (org.openqa.selenium.TimeoutException e) {

            System.out.println(
                    "No autocomplete suggestion found for: " + name
            );
        }


        // Click Search
        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)
        ).click();


        // Wait for loading to finish
        By loader =
                By.cssSelector(".oxd-form-loader");

        try {

            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(loader)
            );

        } catch (Exception ignored) {
        }


        // Wait for table
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-table-body")
                )
        );
    }


    // =========================
    // Verify Search Results
    // =========================

    public boolean resultsContain(String name) {

        By tableBody =
                By.cssSelector(".oxd-table-body");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(tableBody)
        );

        String tableText =
                driver.findElement(tableBody).getText();

        System.out.println(
                "===== SEARCH RESULTS ====="
        );

        System.out.println(tableText);

        System.out.println(
                "=========================="
        );

        return tableText
                .toLowerCase()
                .contains(name.toLowerCase());
    }


    // =========================
    // No Records
    // =========================

    public boolean isNoRecordsDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(noRecords)
        ).isDisplayed();
    }
}