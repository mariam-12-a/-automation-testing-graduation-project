package tests;

import base.BaseTest;
import base.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PIMPage;

public class PIMTests extends BaseTest {

    @Test
    public void searchExistingEmployee() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        PIMPage pimPage = new PIMPage();

        pimPage.openEmployeeList();

        pimPage.searchEmployee("Raja");

        Assert.assertTrue(
                pimPage.resultsContain("Raja"),
                "Employee was not found in search results"
        );
    }

    @Test
    public void searchNonExistingEmployee() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        PIMPage pimPage = new PIMPage();

        pimPage.openEmployeeList();

        pimPage.searchEmployee("ZZZ_No_Employee_999");

        Assert.assertTrue(
                pimPage.isNoRecordsDisplayed(),
                "No Records Found message is not displayed"
        );
    }

    @Test
    public void openAddEmployeePage() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        PIMPage pimPage = new PIMPage();

        pimPage.openAddEmployee();

        Assert.assertTrue(
                DriverManager.getDriver()
                        .getCurrentUrl()
                        .contains("/pim/addEmployee"),
                "URL does not contain /pim/addEmployee"
        );

        Assert.assertTrue(
                pimPage.areAddEmployeeFieldsDisplayed(),
                "First Name and Last Name fields are not displayed"
        );
    }

    @Test
    public void addEmployeeRequiredValidation() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        PIMPage pimPage = new PIMPage();

        pimPage.openAddEmployee();

        pimPage.clickSave();

        Assert.assertTrue(
                pimPage.areFirstNameAndLastNameRequired(),
                "Required validation is not displayed for First Name and Last Name"
        );
    }

    @Test
    public void addEmployeeSuccessfully() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        PIMPage pimPage = new PIMPage();

        pimPage.openAddEmployee();

        String firstName = "Mariam";
        String lastName = "Automation";

        pimPage.enterFirstName(firstName);
        pimPage.enterLastName(lastName);

        pimPage.clickSave();

        // Verify Personal Details page
        Assert.assertTrue(
                pimPage.isPersonalDetailsDisplayed(),
                "Personal Details page is not displayed"
        );

        // Go back to Employee List
        pimPage.openEmployeeList();

        // Search for the newly created employee
        pimPage.searchEmployee(firstName);

        // Verify employee exists
        Assert.assertTrue(
                pimPage.resultsContain(firstName),
                "New employee was not found in Employee List"
        );
    }
}