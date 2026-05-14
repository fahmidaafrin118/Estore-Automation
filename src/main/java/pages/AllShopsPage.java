package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AllShopsPage {

    WebDriver driver;
    WebDriverWait wait;

    public AllShopsPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Shop cards
    By shopCards =
            By.xpath("//a[contains(@href,'shop')]");

    // Get shop count
    public int getTotalShops() {

        wait.until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(shopCards));

        List<WebElement> shops =
                driver.findElements(shopCards);

        System.out.println("Total Shops: " + shops.size());

        return shops.size();
    }
}