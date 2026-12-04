package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//div[@id='content']//h2[normalize-space()='My Account']")
    WebElement Myacc;

    public boolean isMyaccountexists() {
        try {
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(3));

            return wait.until(
                    ExpectedConditions.visibilityOf(Myacc)
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }
}