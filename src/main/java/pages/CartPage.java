package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage extends WaitUtils {

    // Cart page locators
    private final By cartIcon = By.className("shopping_cart_link");
    private final By checkoutButton = By.id("checkout");

    // Cart page methods

    // Click Cart icon
    public void clickCartIcon() {
        waitForElementToBeClickable(cartIcon).click();
    }

    // Click Checkout button
    public void clickCheckout() {
        waitForElementToBeClickable(checkoutButton).click();
    }

    public CartPage(WebDriver driver) {
        super(driver);
    }
}
