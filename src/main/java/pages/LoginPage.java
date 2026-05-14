package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    By loginButton = By.xpath("//a[contains(text(),'Login')]");

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
}