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

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Cart page methods
    public void clickCartIcon() {
        click(cartIcon);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getCartItemsCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isCartBadgeDisplayed() {
        return isElementPresentAndDisplayed(cartBadge);
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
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
        return getText(cartItemQuantities);
    }

    public void removeBackpack() {
        click(removeBackpackButton);
    }

    public void removeBikeLight() {
        click(removeBikeLightButton);
    }

    public void removeAllItems() {
        while (!driver.findElements(removeButtons).isEmpty()) {
            click(removeButtons);
        }
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }

    public void clickCheckout() {
        click(checkoutButton);
    }

    public boolean isContinueShoppingDisplayed() {
        return isDisplayed(continueShoppingButton);
    }

    public boolean isCheckoutButtonDisplayed() {
        return isDisplayed(checkoutButton);
    }

    public void clickItemTitleByName(String productName) {
        click(By.linkText(productName));
    }
}
