package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[@class='dropdown-toggle']")
    WebElement Account;

    @FindBy(xpath = "//a[text()='Register']")
    WebElement Register;

    @FindBy(xpath = "//a[text()='Login']")
    WebElement login;

    @FindBy(xpath = "//ul[contains(@class,'dropdown-menu')]//a[normalize-space()='Logout']")
    WebElement logout;

    public void Accountclick() {
        Account.click();
    }

    public void clickregister() {
        Register.click();
    }

    public void clicklogin() {
        login.click();
    }

    public void clicklogout() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.elementToBeClickable(logout)
        ).click();
    }
}