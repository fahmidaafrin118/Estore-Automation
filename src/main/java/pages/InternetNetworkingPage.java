package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InternetNetworkingPage {

    WebDriver driver;
    WebDriverWait wait;

    public InternetNetworkingPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Category title
    By categoryTitle =
            By.tagName("h1");

    // Product cards
    By productCards =
            By.xpath("//div[contains(@class,'col')]");

    // Get category title
    public String getCategoryTitle() {

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(categoryTitle));

        return driver.findElement(categoryTitle).getText();
    }

    // Get total products
    public int getTotalProducts() {

        wait.until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(productCards));

        List<WebElement> products =
                driver.findElements(productCards);

        System.out.println("Products Found: " + products.size());

        return products.size();
    }
}