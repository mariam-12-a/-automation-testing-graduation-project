package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SidebarPage;

public class SidebarTests extends BaseTest {

    @Test
    public void verifySidebarMenu() {

        LoginPage loginPage = new LoginPage();

        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        SidebarPage sidebarPage = new SidebarPage();

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("Admin"),
                "Admin menu item is not displayed"
        );

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("PIM"),
                "PIM menu item is not displayed"
        );

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("Leave"),
                "Leave menu item is not displayed"
        );

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("Time"),
                "Time menu item is not displayed"
        );

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("Recruitment"),
                "Recruitment menu item is not displayed"
        );

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("My Info"),
                "My Info menu item is not displayed"
        );

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("Performance"),
                "Performance menu item is not displayed"
        );

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("Dashboard"),
                "Dashboard menu item is not displayed"
        );

        Assert.assertTrue(
                sidebarPage.isMenuItemDisplayed("Directory"),
                "Directory menu item is not displayed"
        );
    }
}