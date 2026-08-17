package tests;

import utils.RetryAnalyzer;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

public class LoginTests extends BaseTest {

    @Test
    public void validLogin() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        DashboardPage dashboardPage = new DashboardPage();

        Assert.assertTrue(
                dashboardPage.getCurrentUrl().contains("/dashboard/index"),
                "URL does not contain /dashboard/index"
        );
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Description("Verify login with invalid username and password")
    @Severity(SeverityLevel.CRITICAL)
    public void invalidLogin() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("WrongUser");
        loginPage.enterPassword("WrongPassword");
        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isInvalidCredentialsDisplayed(),
                "Invalid credentials message is not displayed"
        );
    }

    @Test
    public void emptyLogin() {

        LoginPage loginPage = new LoginPage();

        loginPage.clickLogin();

        Assert.assertEquals(
                loginPage.getRequiredMessagesCount(),
                2,
                "Required message should appear under both fields"
        );
    }
}