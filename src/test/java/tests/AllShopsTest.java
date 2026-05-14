package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AllShopsPage;

public class AllShopsTest extends BaseTest {

    AllShopsPage allShopsPage;

    @BeforeMethod
    public void start() {

        setup();

        driver.get("https://estore.link3.net/all-shops");

        allShopsPage = new AllShopsPage(driver);
    }

    @Test
    public void verifyAllShopsPage() {

        int totalShops =
                allShopsPage.getTotalShops();

        Assert.assertTrue(totalShops > 0);
    }

    @AfterMethod
    public void end() {

        tearDown();
    }
}