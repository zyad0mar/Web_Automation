package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class InventoryPage extends WaitUtils {
    // Inventory page locators
    private final By backpackItem = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeBackpack= By.id("remove-sauce-labs-backpack");
    private final By backpackPrice = By.cssSelector("[data-test='inventory-item-price']");
    private final By bikeLightItem = By.id("add-to-cart-sauce-labs-bike-light");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logout = By.id("logout_sidebar_link");

    // Inventory page methods
    public void addBackpackToCart() {
        waitForElementToBeClickable(backpackItem).click();
    }
    public void addBikeLightToCart(){
        waitForElementToBeClickable(bikeLightItem).click();
    }
    public void clickMenuButton(){
        waitForElementToBeClickable(menuButton).click();
    }
    public void clickLogout(){
        waitForElementToBeClickable(logout).click();
    }

    public boolean isBackpackAdded() {
        return waitForElementToBeVisible(removeBackpack).isDisplayed();
    }
    public String getBackpackPrice() {
        return waitForElementToBeVisible(backpackPrice).getText();
    }

    public InventoryPage(WebDriver driver) {
        super(driver);
    }
}