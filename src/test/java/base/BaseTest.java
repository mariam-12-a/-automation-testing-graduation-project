package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    public void setUp() {

        DriverManager.initDriver();

        DriverManager.getDriver().get(
                "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );
    }

    @AfterMethod
    public void tearDown() {

        DriverManager.quitDriver();
    }
}
