package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;
import java.util.ArrayList;
import java.util.List;

public class CartPage extends WaitUtils {

    // Cart page locators
    private final By pageTitle = By.className("title");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartItems = By.className("cart_item");
    private final By cartItemNames = By.className("inventory_item_name");
    private final By cartItemPrices = By.className("inventory_item_price");
    private final By cartItemQuantities = By.className("cart_quantity");
    private final By removeButtons = By.cssSelector(".cart_button");

    private final By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    private final By removeBikeLightButton = By.id("remove-sauce-labs-bike-light");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By checkoutButton = By.id("checkout");

    // Cart page methods
    public void clickCartIcon() {
        waitForElementToBeClickable(cartIcon).click();
    }

    public String getPageTitle() {
        return waitForElementToBeVisible(pageTitle).getText();
    }

    public int getCartItemsCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(cartBadge).isEmpty() && driver.findElement(cartBadge).isDisplayed();
    }

    public String getCartBadgeCount() {
        return waitForElementToBeVisible(cartBadge).getText();
    }

    public List<String> getCartItemNames() {
        List<WebElement> elements = driver.findElements(cartItemNames);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public List<String> getCartItemPrices() {
        List<WebElement> elements = driver.findElements(cartItemPrices);
        List<String> prices = new ArrayList<>();
        for (WebElement el : elements) {
            prices.add(el.getText());
        }
        return prices;
    }

    public String getFirstItemQuantity() {
        return waitForElementToBeVisible(cartItemQuantities).getText();
    }

    public void removeBackpack() {
        waitForElementToBeClickable(removeBackpackButton).click();
    }

    public void removeBikeLight() {
        waitForElementToBeClickable(removeBikeLightButton).click();
    }

    public void removeAllItems() {
        List<WebElement> buttons = driver.findElements(removeButtons);
        while (!buttons.isEmpty()) {
            buttons.get(0).click();
            buttons = driver.findElements(removeButtons);
        }
    }

    public void clickContinueShopping() {
        waitForElementToBeClickable(continueShoppingButton).click();
    }

    public void clickCheckout() {
        waitForElementToBeClickable(checkoutButton).click();
    }

    public boolean isContinueShoppingDisplayed() {
        return waitForElementToBeVisible(continueShoppingButton).isDisplayed();
    }

    public boolean isCheckoutButtonDisplayed() {
        return waitForElementToBeVisible(checkoutButton).isDisplayed();
    }

    public void clickItemTitleByName(String productName) {
        waitForElementToBeClickable(By.linkText(productName)).click();
    }

    public CartPage(WebDriver driver) {
        super(driver);
    }
}
