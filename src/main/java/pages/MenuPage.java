package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.WaitUtils;

public class MenuPage extends WaitUtils {

    // Menu locators
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By closeMenuButton = By.id("react-burger-cross-btn");
    private final By menuWrap = By.className("bm-menu-wrap");

    private final By allItemsLink = By.id("inventory_sidebar_link");
    private final By aboutLink = By.id("about_sidebar_link");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By resetAppStateLink = By.id("reset_sidebar_link");

    // Dynamic catalog locators
    private final By dynamicCatalogButton = By.xpath("//*[contains(text(),'Dynamic Catalog')]");
    private final By lazyLoadLink = By.linkText("Lazy Load");
    private final By spinnerLink = By.linkText("Spinner");
    private final By sliderLink = By.linkText("Slider");

    // Cart badge and product button
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");

    // Footer locators
    private final By twitterLink = By.cssSelector("a[href='https://x.com/saucelabs']");
    private final By facebookLink = By.cssSelector("a[href='https://www.facebook.com/saucelabs']");
    private final By linkedinLink = By.cssSelector("a[href='https://www.linkedin.com/company/sauce-labs/']");
    private final By footerCopyright = By.className("footer_copy");

    // Menu methods
    public void openMenu() {
        waitForElementToBeClickable(menuButton).click();
        waitForElementToBeVisible(allItemsLink);
    }

    public void closeMenu() {
        waitForElementToBeClickable(closeMenuButton).click();
        wait.until(ExpectedConditions.attributeToBe(menuWrap, "aria-hidden", "true"));
    }

    public void closeMenuWithEscape() {
        driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
        wait.until(ExpectedConditions.attributeToBe(menuWrap, "aria-hidden", "true"));
    }

    public boolean isMenuClosed() {
        return "true".equals(driver.findElement(menuWrap).getAttribute("aria-hidden"));
    }

    public boolean areAllMenuItemsDisplayed() {
        return waitForElementToBeVisible(allItemsLink).isDisplayed()
                && waitForElementToBeVisible(aboutLink).isDisplayed()
                && waitForElementToBeVisible(logoutLink).isDisplayed()
                && waitForElementToBeVisible(resetAppStateLink).isDisplayed()
                && waitForElementToBeVisible(closeMenuButton).isDisplayed();
    }

    public void clickAllItems() {
        openMenu();
        waitForElementToBeClickable(allItemsLink).click();
    }

    public String getAboutHref() {
        openMenu();
        return waitForElementToBeVisible(aboutLink).getAttribute("href");
    }

    public void clickAbout() {
        openMenu();
        waitForElementToBeClickable(aboutLink).click();
    }

    public void clickLogout() {
        openMenu();
        waitForElementToBeClickable(logoutLink).click();
    }

    public void clickResetAppState() {
        openMenu();
        waitForElementToBeClickable(resetAppStateLink).click();
    }

    public void expandDynamicCatalog() {
        waitForElementToBeClickable(dynamicCatalogButton).click();
    }

    public boolean areDynamicCatalogSubLinksDisplayed() {
        return waitForElementToBeVisible(lazyLoadLink).isDisplayed()
                && waitForElementToBeVisible(spinnerLink).isDisplayed()
                && waitForElementToBeVisible(sliderLink).isDisplayed();
    }

    public void clickLazyLoad() {
        waitForElementToBeClickable(lazyLoadLink).click();
    }

    public void clickSpinner() {
        waitForElementToBeClickable(spinnerLink).click();
    }

    public void clickSlider() {
        waitForElementToBeClickable(sliderLink).click();
    }

    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(cartBadge).isEmpty() && driver.findElement(cartBadge).isDisplayed();
    }

    public String getCartBadgeCount() {
        return waitForElementToBeVisible(cartBadge).getText();
    }

    public boolean isBackpackAddButtonDisplayed() {
        return waitForElementToBeVisible(addBackpackButton).isDisplayed();
    }

    public WebElement getTwitterLink() {
        return waitForElementToBeVisible(twitterLink);
    }

    public WebElement getFacebookLink() {
        return waitForElementToBeVisible(facebookLink);
    }

    public WebElement getLinkedinLink() {
        return waitForElementToBeVisible(linkedinLink);
    }

    public String getFooterCopyrightText() {
        return waitForElementToBeVisible(footerCopyright).getText();
    }

    public MenuPage(WebDriver driver) {
        super(driver);
    }
}
