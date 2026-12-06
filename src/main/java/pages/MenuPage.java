package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

    public MenuPage(WebDriver driver) {
        super(driver);
    }

    // Menu methods
    public void openMenu() {
        click(menuButton);
        waitForElementToBeVisible(allItemsLink);
    }

    public void closeMenu() {
        click(closeMenuButton);
        waitForAttributeToBe(menuWrap, "aria-hidden", "true");
    }

    public void closeMenuWithEscape() {
        sendEscapeToActiveElement();
        waitForAttributeToBe(menuWrap, "aria-hidden", "true");
    }

    public boolean isMenuClosed() {
        return "true".equals(driver.findElement(menuWrap).getAttribute("aria-hidden"));
    }

    public boolean areAllMenuItemsDisplayed() {
        return isDisplayed(allItemsLink)
                && isDisplayed(aboutLink)
                && isDisplayed(logoutLink)
                && isDisplayed(resetAppStateLink)
                && isDisplayed(closeMenuButton);
    }

    public void clickAllItems() {
        openMenu();
        click(allItemsLink);
    }

    public String getAboutHref() {
        openMenu();
        return getAttribute(aboutLink, "href");
    }

    public void clickAbout() {
        openMenu();
        click(aboutLink);
    }

    public void clickLogout() {
        openMenu();
        click(logoutLink);
    }

    public void clickResetAppState() {
        openMenu();
        click(resetAppStateLink);
    }

    public void expandDynamicCatalog() {
        click(dynamicCatalogButton);
    }

    public boolean areDynamicCatalogSubLinksDisplayed() {
        return isDisplayed(lazyLoadLink)
                && isDisplayed(spinnerLink)
                && isDisplayed(sliderLink);
    }

    public void clickLazyLoad() {
        click(lazyLoadLink);
    }

    public void clickSpinner() {
        click(spinnerLink);
    }

    public void clickSlider() {
        click(sliderLink);
    }

    public boolean isCartBadgeDisplayed() {
        return isElementPresentAndDisplayed(cartBadge);
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }

    public boolean isBackpackAddButtonDisplayed() {
        return isDisplayed(addBackpackButton);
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
        return getText(footerCopyright);
    }
}
