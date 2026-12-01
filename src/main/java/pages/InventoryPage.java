package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class InventoryPage extends WaitUtils {
    // Inventory page locators
    private final By backpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeButton = By.id("remove-sauce-labs-backpack");
    private final By backpackPrice = By.cssSelector("[data-test='inventory-item-price']");

    // Inventory page methods
    public void addBackpackToCart() {
        waitForElementToBeClickable(backpackButton).click();
    }

    public boolean isBackpackAdded() {
        return waitForElementToBeVisible(removeButton).isDisplayed();
    }

    public String getBackpackPrice() {
        return waitForElementToBeVisible(backpackPrice).getText();
    }

    public InventoryPage(WebDriver driver) {
        super(driver);
    }
}