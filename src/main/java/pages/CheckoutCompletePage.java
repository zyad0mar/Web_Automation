package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutCompletePage extends WaitUtils {

    // Checkout Complete locators
    private final By pageTitle = By.className("title");
    private final By completeHeader = By.className("complete-header");


    // Checkout Complete Methods locators
    public String getPageTitle() {
        return waitForElementToBeVisible(pageTitle).getText();
    }
    public String getCompleteHeader() {
        return waitForElementToBeVisible(completeHeader).getText();
    }

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }
}