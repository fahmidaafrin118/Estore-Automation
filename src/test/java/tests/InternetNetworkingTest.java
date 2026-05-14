package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.InternetNetworkingPage;

public class InternetNetworkingTest extends BaseTest {

    InternetNetworkingPage networkingPage;

    @BeforeMethod
    public void start() {

        setup();

        driver.get(
            "https://estore.link3.net/category/internet-networking"
        );

        networkingPage =
                new InternetNetworkingPage(driver);
    }

    @Test
    public void verifyInternetNetworkingPage() {

        String title =
                networkingPage.getCategoryTitle();

        System.out.println("Category Title: " + title);

        int totalProducts =
                networkingPage.getTotalProducts();

        Assert.assertTrue(totalProducts > 0);
    }

    @AfterMethod
    public void end() {

        tearDown();
    }
}