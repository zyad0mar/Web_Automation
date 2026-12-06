package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import pages.MenuPage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTests extends BaseTest {

    // Products Display
    @Test
    public void verifyInventoryPageLayoutAndHeader() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        Assert.assertTrue(inventoryPage.isAppLogoDisplayed());
        Assert.assertTrue(inventoryPage.isSortDropdownDisplayed());
        Assert.assertEquals(inventoryPage.getProductsCount(), 6);
    }

    @Test
    public void verifyAllProductCardsInformation() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        List<String> names = inventoryPage.getAllProductNames();
        List<WebElement> descriptions = inventoryPage.getAllProductDescriptions();
        List<Double> prices = inventoryPage.getAllProductPrices();
        List<WebElement> images = inventoryPage.getAllProductImages();

        Assert.assertEquals(names.size(), 6);
        for (int i = 0; i < 6; i++) {
            Assert.assertFalse(names.get(i).isEmpty());
            Assert.assertFalse(descriptions.get(i).getText().isEmpty());
            Assert.assertTrue(prices.get(i) > 0);
            Assert.assertEquals(images.get(i).getAttribute("alt"), names.get(i));
        }
    }

    @Test
    public void verifyProblemUserInventoryPageAndUIElements() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("problem_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "https://www.saucedemo.com/inventory.html"
        );

        Assert.assertTrue(inventoryPage.areAllProductImagesLoaded());

        inventoryPage.addBoltTShirtToCart();

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.addBackpackToCart();

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "2");

        inventoryPage.removeBackpackFromCart();

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        Assert.assertTrue(inventoryPage.isBackpackAddButtonDisplayed());
    }
    @Test
    public void addProductToCartTest() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        Assert.assertTrue(inventoryPage.isBackpackAdded());
    }

    @Test
    public void verifyProductSelectionPersistenceAcrossReload() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        MenuPage menuPage = new MenuPage(driver);
        Assert.assertEquals(menuPage.getCartBadgeCount(), "1");

        driver.navigate().refresh();

        Assert.assertTrue(inventoryPage.isBackpackAdded());
        Assert.assertEquals(menuPage.getCartBadgeCount(), "1");
    }

    // Sorting Products
    @Test
    public void verifySortingByNameAToZ() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.selectSortOption("Name (A to Z)");

        List<String> actualNames = inventoryPage.getAllProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);

        Assert.assertEquals(actualNames, expectedNames);
    }

    @Test
    public void verifySortingByNameZToA() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.selectSortOption("Name (Z to A)");

        List<String> actualNames = inventoryPage.getAllProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());

        Assert.assertEquals(actualNames, expectedNames);
    }

    @Test
    public void verifySortingByPriceLowToHigh() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.selectSortOption("Price (low to high)");

        List<Double> actualPrices = inventoryPage.getAllProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices);
    }

    @Test
    public void verifySortingByPriceHighToLow() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.selectSortOption("Price (high to low)");

        List<Double> actualPrices = inventoryPage.getAllProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        expectedPrices.sort(Collections.reverseOrder());

        Assert.assertEquals(actualPrices, expectedPrices);
    }

    @Test
    public void verifyCartButtonStateRemainsAfterSorting() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.selectSortOption("Price (low to high)");

        Assert.assertTrue(inventoryPage.isBackpackAdded());
    }

    // Product Details & Name/Price Consistency
    @Test
    public void verifyProductDetailsNavigationByTitleAndImage() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.openBackpackDetailsByTitle();
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory-item.html?id=4"));
        Assert.assertEquals(inventoryPage.getDetailsProductName(), "Sauce Labs Backpack");

        inventoryPage.clickBackToProducts();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        inventoryPage.openBackpackDetailsByImage();
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory-item.html?id=4"));
        Assert.assertEquals(inventoryPage.getDetailsProductName(), "Sauce Labs Backpack");
    }

    @Test
    public void verifyProductNamePriceAndDescriptionConsistency() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        String expectedPrice = inventoryPage.getBackpackPrice();
        String expectedDesc = inventoryPage.getBackpackDescription();

        inventoryPage.openBackpackDetailsByTitle();

        Assert.assertEquals(inventoryPage.getDetailsProductName(), "Sauce Labs Backpack");
        Assert.assertEquals(inventoryPage.getDetailsProductPrice(), expectedPrice);
        Assert.assertEquals(inventoryPage.getDetailsProductDescription(), expectedDesc);
        Assert.assertTrue(inventoryPage.isDetailsImageDisplayed());
    }

    @Test
    public void verifyAddAndRemoveFromProductDetailsPage() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.openBackpackDetailsByTitle();

        inventoryPage.clickDetailsAddToCart();
        MenuPage menuPage = new MenuPage(driver);
        Assert.assertTrue(inventoryPage.isDetailsRemoveDisplayed());
        Assert.assertEquals(menuPage.getCartBadgeCount(), "1");

        inventoryPage.clickDetailsRemove();
        Assert.assertTrue(inventoryPage.isDetailsAddToCartDisplayed());
        Assert.assertFalse(menuPage.isCartBadgeDisplayed());
    }

    @Test
    public void verifyBackToProductsPreservesCartUpdates() {
        login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.openBikeLightDetailsByTitle();
        inventoryPage.clickDetailsAddToCart();
        inventoryPage.clickBackToProducts();

        MenuPage menuPage = new MenuPage(driver);
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(menuPage.getCartBadgeCount(), "1");
    }

    private void login(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }
}