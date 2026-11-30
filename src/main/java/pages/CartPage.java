package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage extends WaitUtils {

    // Cart page locators
    private final By checkoutButton = By.id("checkout");

    // Cart page methods
    public void clickCheckout() {
        waitForElementToBeClickable(checkoutButton).click();
    }

    public CartPage(WebDriver driver) {
        super(driver);
    }
}
