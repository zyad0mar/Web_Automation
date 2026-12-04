package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import java.util.List;

public class CartTests extends BaseTest {

    // Empty Cart & Navigation
    @Test
    public void verifyEmptyCartStateAndControls() {
        login("standard_user", "secret_sauce");

        CartPage cartPage = new CartPage(driver);
        Assert.assertFalse(cartPage.isCartBadgeDisplayed());

        cartPage.clickCartIcon();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
        Assert.assertEquals(cartPage.getPageTitle(), "Your Cart");
        Assert.assertEquals(cartPage.getCartItemsCount(), 0);
        Assert.assertTrue(cartPage.isContinueShoppingDisplayed());
        Assert.assertTrue(cartPage.isCheckoutButtonDisplayed());
    }

    @Test
    public void navigateToCheckoutTest() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");
    }

    // Add to Cart & Cart Badge Count
    @Test
    public void verifyAddMultipleItemsAndCartBadgeCount() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);

        inventoryPage.addBackpackToCart();
        Assert.assertEquals(cartPage.getCartBadgeCount(), "1");

        inventoryPage.addBikeLightToCart();
        Assert.assertEquals(cartPage.getCartBadgeCount(), "2");

        cartPage.clickCartIcon();
        Assert.assertEquals(cartPage.getCartItemsCount(), 2);
    }

    // Cart Items & Prices
    @Test
    public void verifyAddedProductDetailsAndPricesInCart() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        String expectedPrice = inventoryPage.getBackpackPrice();
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();

        List<String> names = cartPage.getCartItemNames();
        List<String> prices = cartPage.getCartItemPrices();

        Assert.assertEquals(cartPage.getFirstItemQuantity(), "1");
        Assert.assertTrue(names.contains("Sauce Labs Backpack"));
        Assert.assertTrue(names.contains("Sauce Labs Bike Light"));
        Assert.assertEquals(prices.get(0), expectedPrice);
        Assert.assertEquals(prices.get(1), "$9.99");
    }

    // Remove from Cart
    @Test
    public void verifyRemoveSingleItemFromCart() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        Assert.assertEquals(cartPage.getCartBadgeCount(), "2");

        cartPage.removeBikeLight();

        Assert.assertEquals(cartPage.getCartItemsCount(), 1);
        Assert.assertEquals(cartPage.getCartBadgeCount(), "1");
        Assert.assertTrue(cartPage.getCartItemNames().contains("Sauce Labs Backpack"));
    }

    @Test
    public void verifyRemoveAllItemsClearsCartAndBadge() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.removeAllItems();

        Assert.assertEquals(cartPage.getCartItemsCount(), 0);
        Assert.assertFalse(cartPage.isCartBadgeDisplayed());
    }

    @Test
    public void verifyRemoveItemDirectlyFromInventoryPage() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);

        inventoryPage.addBackpackToCart();
        Assert.assertEquals(cartPage.getCartBadgeCount(), "1");

        inventoryPage.removeBackpackFromCart();
        Assert.assertTrue(inventoryPage.isBackpackAddButtonDisplayed());
        Assert.assertFalse(cartPage.isCartBadgeDisplayed());
    }

    // Continue Shopping & Cart Persistence
    @Test
    public void verifyContinueShoppingReturnsToInventoryWithCartIntact() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickContinueShopping();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(cartPage.getCartBadgeCount(), "1");
        Assert.assertTrue(inventoryPage.isBackpackAdded());
    }

    @Test
    public void verifyCartPersistenceAcrossPageReload() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        driver.navigate().refresh();

        Assert.assertEquals(cartPage.getCartItemsCount(), 2);
        Assert.assertEquals(cartPage.getCartBadgeCount(), "2");
    }

    @Test
    public void verifyNavigatingFromCartItemToProductDetails() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickItemTitleByName("Sauce Labs Backpack");

        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory-item.html?id=4"));
        Assert.assertTrue(inventoryPage.isDetailsRemoveDisplayed());
    }

    private void login(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }
}
