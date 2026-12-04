package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class NavigationAndE2ETests extends BaseTest {

    // Menu Navigation
    @Test
    public void verifyBurgerMenuDisplaysAllItems() {
        login("standard_user", "secret_sauce");

        MenuPage menuPage = new MenuPage(driver);
        menuPage.openMenu();

        Assert.assertTrue(menuPage.areAllMenuItemsDisplayed());
    }

    @Test
    public void verifyClosingMenuViaButtonAndEscape() {
        login("standard_user", "secret_sauce");

        MenuPage menuPage = new MenuPage(driver);

        menuPage.openMenu();
        menuPage.closeMenu();
        Assert.assertTrue(menuPage.isMenuClosed());

        menuPage.openMenu();
        menuPage.closeMenuWithEscape();
        Assert.assertTrue(menuPage.isMenuClosed());
    }

    @Test
    public void verifyAllItemsNavigationFromSubpages() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");

        MenuPage menuPage = new MenuPage(driver);
        menuPage.clickAllItems();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        cartPage.clickCartIcon();
        cartPage.clickCheckout();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");

        menuPage.clickAllItems();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void verifyDynamicCatalogSubmenuLinks() {
        login("standard_user", "secret_sauce");

        MenuPage menuPage = new MenuPage(driver);
        menuPage.openMenu();
        menuPage.expandDynamicCatalog();
        Assert.assertTrue(menuPage.areDynamicCatalogSubLinksDisplayed());

        menuPage.clickLazyLoad();
        Assert.assertTrue(driver.getCurrentUrl().contains("dynamic-catalog-lazy-load.html"));

        menuPage.openMenu();
        menuPage.expandDynamicCatalog();
        menuPage.clickSpinner();
        Assert.assertTrue(driver.getCurrentUrl().contains("dynamic-catalog-spinner.html"));

        menuPage.openMenu();
        menuPage.expandDynamicCatalog();
        menuPage.clickSlider();
        Assert.assertTrue(driver.getCurrentUrl().contains("dynamic-catalog-slider.html"));
    }

    @Test
    public void verifyLogoutTerminatesSession() {
        login("standard_user", "secret_sauce");

        MenuPage menuPage = new MenuPage(driver);
        menuPage.clickLogout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertNull(driver.manage().getCookieNamed("session-username"));

        driver.get("https://www.saucedemo.com/inventory.html");
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.actualError().contains("You can only access '/inventory.html' when you are logged in."));
    }

    @Test
    public void verifyBrowserBackAndForwardNavigation() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        driver.findElement(By.id("item_4_title_link")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory-item.html?id=4"));

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");

        cartPage.clickCheckout();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");

        driver.navigate().back();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
        driver.navigate().back();
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory-item.html?id=4"));
        driver.navigate().back();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        driver.navigate().forward();
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory-item.html?id=4"));
        driver.navigate().forward();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
    }

    @Test
    public void verifyBrowserBackAfterLogout() {
        login("standard_user", "secret_sauce");

        MenuPage menuPage = new MenuPage(driver);
        menuPage.clickLogout();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");

        driver.navigate().back();
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertEquals(loginPage.actualError(),
                "Epic sadface: You can only access '/inventory.html' when you are logged in.");
    }

    @Test
    public void verifyFooterLinksAndCopyright() {
        login("standard_user", "secret_sauce");
        MenuPage menuPage = new MenuPage(driver);

        String[] pages = {
                "https://www.saucedemo.com/inventory.html",
                "https://www.saucedemo.com/cart.html",
                "https://www.saucedemo.com/checkout-step-one.html"
        };

        for (String url : pages) {
            driver.get(url);

            Assert.assertEquals(menuPage.getTwitterLink().getAttribute("target"), "_blank");
            Assert.assertEquals(menuPage.getTwitterLink().getAttribute("rel"), "noreferrer");

            Assert.assertEquals(menuPage.getFacebookLink().getAttribute("target"), "_blank");
            Assert.assertEquals(menuPage.getFacebookLink().getAttribute("rel"), "noreferrer");

            Assert.assertEquals(menuPage.getLinkedinLink().getAttribute("target"), "_blank");
            Assert.assertEquals(menuPage.getLinkedinLink().getAttribute("rel"), "noreferrer");

            Assert.assertEquals(menuPage.getFooterCopyrightText(),
                    "© 2026 Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy");
        }
    }

    // About & Reset App State
    @Test
    public void verifyAboutLinkForStandardAndProblemUser() {
        login("standard_user", "secret_sauce");
        MenuPage menuPage = new MenuPage(driver);
        Assert.assertEquals(menuPage.getAboutHref(), "https://saucelabs.com/");
        menuPage.closeMenu();
        menuPage.clickLogout();

        login("problem_user", "secret_sauce");
        Assert.assertEquals(menuPage.getAboutHref(), "https://saucelabs.com/error/404");
    }

    @Test
    public void verifyResetAppStateFromCartPage() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();

        MenuPage menuPage = new MenuPage(driver);
        Assert.assertEquals(menuPage.getCartBadgeCount(), "2");

        menuPage.clickResetAppState();
        menuPage.closeMenu();

        Assert.assertFalse(menuPage.isCartBadgeDisplayed());

        menuPage.clickAllItems();
        Assert.assertTrue(menuPage.isBackpackAddButtonDisplayed());
    }

    @Test
    public void verifyResetAppStateOnInventoryPage() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();

        MenuPage menuPage = new MenuPage(driver);
        menuPage.clickResetAppState();
        menuPage.closeMenu();

        Assert.assertFalse(menuPage.isCartBadgeDisplayed());
        Assert.assertTrue(menuPage.isBackpackAddButtonDisplayed());
    }

    // Complete Purchase Flow
    @Test
    public void verifyCompletePurchaseFlow() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();

        MenuPage menuPage = new MenuPage(driver);
        Assert.assertEquals(menuPage.getCartBadgeCount(), "2");

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
        cartPage.clickCheckout();

        CheckoutInformationPage infoPage = new CheckoutInformationPage(driver);
        Assert.assertEquals(infoPage.getPageTitle(), "Checkout: Your Information");
        infoPage.enterFirstName("Alex");
        infoPage.enterLastName("Mercer");
        infoPage.enterPostalCode("94105");
        infoPage.clickContinue();

        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver);
        Assert.assertEquals(overviewPage.getPageTitle(), "Checkout: Overview");
        Assert.assertEquals(overviewPage.getItemTotal(), "Item total: $39.98");
        Assert.assertEquals(overviewPage.getTax(), "Tax: $3.20");
        Assert.assertEquals(overviewPage.getTotal(), "Total: $43.18");
        overviewPage.clickFinish();

        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
        Assert.assertEquals(completePage.getPageTitle(), "Checkout: Complete!");
        Assert.assertEquals(completePage.getCompleteHeader(), "Thank you for your order!");
        Assert.assertFalse(menuPage.isCartBadgeDisplayed());

        completePage.clickBackHome();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    // Integration Testing
    @Test
    public void verifyCartPersistenceAcrossLogoutAndLogin() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBikeLightToCart();

        MenuPage menuPage = new MenuPage(driver);
        Assert.assertEquals(menuPage.getCartBadgeCount(), "1");

        menuPage.clickLogout();
        login("standard_user", "secret_sauce");

        Assert.assertEquals(menuPage.getCartBadgeCount(), "1");
    }

    @Test
    public void verifyCheckoutCancelAndResetAppState() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();

        CheckoutInformationPage infoPage = new CheckoutInformationPage(driver);
        infoPage.enterFirstName("Alex");
        infoPage.enterLastName("Mercer");
        infoPage.enterPostalCode("94105");
        infoPage.clickContinue();

        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver);
        overviewPage.clickCancel();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        MenuPage menuPage = new MenuPage(driver);
        Assert.assertEquals(menuPage.getCartBadgeCount(), "1");

        menuPage.clickResetAppState();
        menuPage.closeMenu();
        Assert.assertFalse(menuPage.isCartBadgeDisplayed());
    }

    private void login(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }
}
