package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SearchPage;

public class SearchTest extends BaseTest {

    SearchPage searchPage;

    @BeforeMethod
    public void start() {

        setup();

        driver.get("https://estore.link3.net/search");

        searchPage = new SearchPage(driver);
    }

    @Test
    public void verifySearchFunctionality() {

        searchPage.searchProduct("router");

        int totalProducts =
                searchPage.getProductCount();

        System.out.println(
                "Total Products Found: "
                        + totalProducts
        );

        Assert.assertTrue(totalProducts > 0);
    }

    @AfterMethod
    public void end() {

        tearDown();
    }
}