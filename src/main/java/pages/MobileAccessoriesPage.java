package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MobileAccessoriesPage {

    WebDriver driver;
    WebDriverWait wait;

    public MobileAccessoriesPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Product cards
    By productCards =
            By.xpath("//div[contains(@class,'col')]");

    // Category title
    By categoryTitle =
            By.tagName("h1");

    // Get page title
    public String getCategoryTitle() {

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(categoryTitle));

        return driver.findElement(categoryTitle).getText();
    }

    // Get total products
    public int getProductCount() {

        wait.until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(productCards));

        List<WebElement> products =
                driver.findElements(productCards);

        System.out.println("Products Found: " + products.size());

        return products.size();
    }
}