package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LifestyleGadgetsPage;

public class LifestyleGadgetsTest extends BaseTest {

    LifestyleGadgetsPage lifestylePage;

    @BeforeMethod
    public void start() {

        setup();

        driver.get(
            "https://estore.link3.net/category/lifestyle-gadgets"
        );

        lifestylePage =
                new LifestyleGadgetsPage(driver);
    }

    @Test
    public void verifyLifestyleGadgetsPage() {

        String title =
                lifestylePage.getCategoryTitle();

        System.out.println("Category Title: " + title);

        int totalProducts =
                lifestylePage.getTotalProducts();

        Assert.assertTrue(totalProducts > 0);
    }

    @AfterMethod
    public void end() {

        tearDown();
    }
}