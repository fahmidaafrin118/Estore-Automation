package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.MobileAccessoriesPage;

public class MobileAccessoriesTest extends BaseTest {

    MobileAccessoriesPage mobileAccessoriesPage;

    @BeforeMethod
    public void start() {

        setup();

        driver.get(
            "https://estore.link3.net/category/mobile-accessories"
        );

        mobileAccessoriesPage =
                new MobileAccessoriesPage(driver);
    }

    @Test
    public void verifyMobileAccessoriesPage() {

        String title =
                mobileAccessoriesPage.getCategoryTitle();

        System.out.println("Category Title: " + title);

        int totalProducts =
                mobileAccessoriesPage.getProductCount();

        Assert.assertTrue(totalProducts > 0);
    }

    @AfterMethod
    public void end() {

        tearDown();
    }
}