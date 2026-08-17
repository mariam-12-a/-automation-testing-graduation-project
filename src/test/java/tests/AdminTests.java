package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.LoginPage;
import pages.FooterPage;

public class AdminTests extends BaseTest {

    @Test
    public void verifyAddUserPage() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();


        AdminPage adminPage = new AdminPage();

        // Navigate to Admin > User Management > Users
        adminPage.openUsers();

        // Click Add
        adminPage.clickAddUser();


        // Verify Add User form fields
        Assert.assertTrue(
                adminPage.isUserRoleDisplayed(),
                "User Role field is not displayed"
        );

        Assert.assertTrue(
                adminPage.isEmployeeNameDisplayed(),
                "Employee Name field is not displayed"
        );

        Assert.assertTrue(
                adminPage.isUsernameDisplayed(),
                "Username field is not displayed"
        );

        Assert.assertTrue(
                adminPage.isPasswordDisplayed(),
                "Password field is not displayed"
        );
    }
    @Test
    public void verifyOrangeHRMFooterLink() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        FooterPage footerPage = new FooterPage();

        // Scroll to footer
        footerPage.scrollToFooter();

        // Verify OrangeHRM, Inc text
        Assert.assertTrue(
                footerPage.isOrangeHRMFooterDisplayed(),
                "OrangeHRM, Inc footer link is not displayed"
        );

        // Click footer link
        footerPage.clickOrangeHRMLink();

        // Verify new tab URL
        Assert.assertTrue(
                footerPage.isOrangeHRMUrlOpened(),
                "OrangeHRM website was not opened"
        );
    }
}