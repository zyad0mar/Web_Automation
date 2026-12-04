package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends WaitUtils {

    // Inventory page locators
    private final By pageTitle = By.className("title");
    private final By appLogo = By.className("app_logo");
    private final By sortDropdown = By.className("product_sort_container");
    private final By inventoryItems = By.className("inventory_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemDescriptions = By.className("inventory_item_desc");
    private final By itemPrices = By.className("inventory_item_price");
    private final By itemImages = By.cssSelector(".inventory_item_img img");

    private final By backpackItem = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeBackpack = By.id("remove-sauce-labs-backpack");
    private final By backpackPrice = By.cssSelector("[data-test='inventory-item-price']");
    private final By backpackTitleLink = By.id("item_4_title_link");
    private final By backpackImageLink = By.id("item_4_img_link");
    private final By boltTShirtItem =
            By.id("add-to-cart-sauce-labs-bolt-t-shirt");

    private final By cartBadge =
            By.className("shopping_cart_badge");

    private final By bikeLightItem = By.id("add-to-cart-sauce-labs-bike-light");
    private final By bikeLightTitleLink = By.id("item_0_title_link");

    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logout = By.id("logout_sidebar_link");

    // Product details locators
    private final By detailsName = By.className("inventory_details_name");
    private final By detailsDescription = By.className("inventory_details_desc");
    private final By detailsPrice = By.className("inventory_details_price");
    private final By detailsImage = By.className("inventory_details_img");
    private final By detailsAddToCart = By.id("add-to-cart");
    private final By detailsRemove = By.id("remove");
    private final By backToProductsButton = By.id("back-to-products");

    // Inventory page methods
    public String getPageTitle() {
        return waitForElementToBeVisible(pageTitle).getText();
    }

    public boolean isAppLogoDisplayed() {
        return waitForElementToBeVisible(appLogo).isDisplayed();
    }

    public boolean isSortDropdownDisplayed() {
        return waitForElementToBeVisible(sortDropdown).isDisplayed();
    }

    public int getProductsCount() {
        waitForElementToBeVisible(inventoryItems);
        return driver.findElements(inventoryItems).size();
    }

    public List<String> getAllProductNames() {
        waitForElementToBeVisible(itemNames);
        List<WebElement> elements = driver.findElements(itemNames);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public List<Double> getAllProductPrices() {
        waitForElementToBeVisible(itemPrices);
        List<WebElement> elements = driver.findElements(itemPrices);
        List<Double> prices = new ArrayList<>();
        for (WebElement el : elements) {
            prices.add(Double.parseDouble(el.getText().replace("$", "")));
        }
        return prices;
    }

    public List<WebElement> getAllProductDescriptions() {
        waitForElementToBeVisible(itemDescriptions);
        return driver.findElements(itemDescriptions);
    }

    public List<WebElement> getAllProductImages() {
        waitForElementToBeVisible(itemImages);
        return driver.findElements(itemImages);
    }

    public void selectSortOption(String visibleText) {
        WebElement dropdown = waitForElementToBeClickable(sortDropdown);
        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);
    }

    public void addBackpackToCart() {
        waitForElementToBeClickable(backpackItem).click();
    }

    public void removeBackpackFromCart() {
        waitForElementToBeClickable(removeBackpack).click();
    }

    public void addBikeLightToCart() {
        waitForElementToBeClickable(bikeLightItem).click();
    }

    public void clickMenuButton() {
        waitForElementToBeClickable(menuButton).click();
    }

    public void clickLogout() {
        waitForElementToBeClickable(logout).click();
    }

    public boolean isBackpackAdded() {
        return waitForElementToBeVisible(removeBackpack).isDisplayed();
    }

    public boolean isBackpackAddButtonDisplayed() {
        return waitForElementToBeVisible(backpackItem).isDisplayed();
    }

    public String getBackpackPrice() {
        return waitForElementToBeVisible(backpackPrice).getText();
    }

    public String getBackpackDescription() {
        return getAllProductDescriptions().get(0).getText();
    }
    public void addBoltTShirtToCart() {
        waitForElementToBeClickable(boltTShirtItem).click();
    }

    public String getCartBadgeCount() {
        return waitForElementToBeVisible(cartBadge).getText();
    }

    public boolean areAllProductImagesLoaded() {
        List<WebElement> images = getAllProductImages();

        if (images.size() != 6) {
            return false;
        }

        for (WebElement image : images) {
            Boolean loaded = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript(
                            "return arguments[0].complete && arguments[0].naturalWidth > 0;",
                            image
                    );

            if (!loaded) {
                return false;
            }
        }

        return true;
    }

    // Product details methods
    public void openBackpackDetailsByTitle() {
        waitForElementToBeClickable(backpackTitleLink).click();
    }

    public void openBackpackDetailsByImage() {
        waitForElementToBeClickable(backpackImageLink).click();
    }

    public void openBikeLightDetailsByTitle() {
        waitForElementToBeClickable(bikeLightTitleLink).click();
    }

    public String getDetailsProductName() {
        return waitForElementToBeVisible(detailsName).getText();
    }

    public String getDetailsProductDescription() {
        return waitForElementToBeVisible(detailsDescription).getText();
    }

    public String getDetailsProductPrice() {
        return waitForElementToBeVisible(detailsPrice).getText();
    }

    public boolean isDetailsImageDisplayed() {
        return waitForElementToBeVisible(detailsImage).isDisplayed();
    }

    public void clickDetailsAddToCart() {
        waitForElementToBeClickable(detailsAddToCart).click();
    }

    public void clickDetailsRemove() {
        waitForElementToBeClickable(detailsRemove).click();
    }

    public boolean isDetailsRemoveDisplayed() {
        return waitForElementToBeVisible(detailsRemove).isDisplayed();
    }

    public boolean isDetailsAddToCartDisplayed() {
        return waitForElementToBeVisible(detailsAddToCart).isDisplayed();
    }

    public void clickBackToProducts() {
        waitForElementToBeClickable(backToProductsButton).click();
    }

    public InventoryPage(WebDriver driver) {
        super(driver);
    }
}