package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {

    WebDriver driver;
    WebDriverWait wait;

    public RegistrationPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // All input fields
    By inputFields = By.tagName("input");

    // Register user
    public void registerUser(
            String name,
            String phone,
            String email,
            String password) {

        wait.until(ExpectedConditions
                .presenceOfAllElementsLocatedBy(inputFields));

        List<WebElement> fields =
                driver.findElements(inputFields);

        System.out.println("Total Input Fields: " + fields.size());

        // Fill registration form
        fields.get(0).sendKeys(name);

        fields.get(1).sendKeys(phone);

        fields.get(2).sendKeys(email);

        fields.get(3).sendKeys(password);

        // Get all buttons
        List<WebElement> buttons =
                driver.findElements(By.tagName("button"));

        System.out.println("Total Buttons: " + buttons.size());

        // Click last button using JavaScript
        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        buttons.get(buttons.size() - 1)
                );
    }
}