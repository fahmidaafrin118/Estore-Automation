package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Search input field
    By searchBox = By.cssSelector("input[type='text']");

    // Product cards
    By productCards = By.xpath("//div[contains(@class,'col')]");

    // Enter search text
    public void enterSearchText(String text) {

        WebElement search =
                wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

        search.clear();

        search.sendKeys(text);

        search.sendKeys(Keys.ENTER);
    }

    // Search product
    public void searchProduct(String productName) {

        enterSearchText(productName);
    }

    // Get product count
    public int getProductCount() {

        wait.until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(productCards));

        List<WebElement> products =
                driver.findElements(productCards);

        System.out.println("Products Found: " + products.size());

        return products.size();
    }
}