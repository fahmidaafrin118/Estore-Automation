package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.RegistrationPage;

public class RegistrationTest extends BaseTest {

    RegistrationPage registrationPage;

    @BeforeMethod
    public void start() {

        setup();

        driver.get(
            "https://estore.link3.net/user/registration"
        );

        registrationPage =
                new RegistrationPage(driver);
    }

    @Test
    public void verifyUserRegistrationPage() {

        registrationPage.registerUser(
                "Test User",
                "01700000000",
                "testuser@gmail.com",
                "Test@123"
        );

        System.out.println("Registration form submitted");
    }

    @AfterMethod
    public void end() {

        tearDown();
    }
}