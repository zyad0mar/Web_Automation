
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;


public class CheckoutTests extends BaseTest {

    //Checkout Information
    @Test
    public void verifyCheckoutInformationPage() {

        navigateToCheckoutInformation();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Assert.assertEquals(checkoutPage.getInformationPageTitle(), "Checkout: Your Information");
        Assert.assertTrue(checkoutPage.isFirstNameDisplayed());
        Assert.assertTrue(checkoutPage.isLastNameDisplayed());
        Assert.assertTrue(checkoutPage.isPostalCodeDisplayed());
        Assert.assertTrue(checkoutPage.isContinueButtonDisplayed());
        Assert.assertTrue(checkoutPage.isCancelButtonDisplayed());
    }

    @Test
    public void verifyCheckoutWithValidData() {

        navigateToCheckoutInformation();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterFirstName("Alex");
        checkoutPage.enterLastName("Mercer");
        checkoutPage.enterPostalCode("94105");
        checkoutPage.clickContinue();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
    }

    @Test
    public void verifyFirstNameRequired() {

        navigateToCheckoutInformation();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterLastName("Mercer");
        checkoutPage.enterPostalCode("94105");
        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: First Name is required"
        );
    }

    @Test
    public void verifyLastNameRequired() {

        navigateToCheckoutInformation();
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterFirstName("Alex");
        checkoutPage.enterPostalCode("94105");

        checkoutPage.clickContinue();
        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: Last Name is required"
        );

    }

    @Test
    public void verifyPostalCodeRequired() {

        navigateToCheckoutInformation();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterFirstName("Alex");
        checkoutPage.enterLastName("Mercer");
        checkoutPage.clickContinue();
        Assert.assertEquals(checkoutPage.getErrorMessage(), "Error: Postal Code is required");
    }

    @Test
    public void verifyAllFieldsRequired(){

        navigateToCheckoutInformation();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                "Error: First Name is required"
        );
    }

    @Test
    public void verifyErrorMessageDismissal() {

        navigateToCheckoutInformation();

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"));
        checkoutPage.clickErrorDismissButton();

        Assert.assertFalse(checkoutPage.isErrorMessageDisplayed());
    }

    @Test
    public void verifyCancelCheckout() {
        navigateToCheckoutInformation();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickCancelInformation();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
    }

    //Checkout Overview
    @Test
    public void verifyCheckoutOverviewPage() {

        navigateToCheckoutOverview();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Assert.assertEquals(checkoutPage.getOverviewPageTitle(), "Checkout: Overview");
        Assert.assertEquals(checkoutPage.getProductName(), "Sauce Labs Backpack");
        Assert.assertTrue(checkoutPage.getProductDescription().contains("carry.allTheThings"));
        Assert.assertEquals(checkoutPage.getProductPrice(), "$29.99");
        Assert.assertEquals(checkoutPage.getPaymentInfo(), "SauceCard #31337");
        Assert.assertEquals(checkoutPage.getShippingInfo(), "Free Pony Express Delivery!");
        Assert.assertEquals(checkoutPage.getItemTotal(), "Item total: $29.99");
        Assert.assertEquals(checkoutPage.getTax(), "Tax: $2.40");
        Assert.assertEquals(checkoutPage.getTotal(), "Total: $32.39");
    }

    @Test
    public void verifyFinishButton() {

        navigateToCheckoutOverview();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickFinish();
        Assert.assertEquals(checkoutPage.getCompletePageTitle(), "Checkout: Complete!");
        Assert.assertEquals(checkoutPage.getCompleteHeader(), "Thank you for your order!");
    }

    @Test
    public void verifyCancelFromCheckoutOverview() {
        navigateToCheckoutOverview();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickCancelOverview();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void verifyBackHomeAfterOrder() {
        navigateToCheckoutOverview();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickFinish();
        checkoutPage.clickBackHome();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void verifyProblemUserCanCompleteCheckoutInformation() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("problem_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterFirstName("Alex");
        checkoutPage.enterLastName("Mercer");
        checkoutPage.enterPostalCode("94105");

        checkoutPage.clickContinue();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
    }

    private void navigateToCheckoutInformation() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();
    }

    private void navigateToCheckoutOverview() {

        navigateToCheckoutInformation();

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.enterFirstName("Alex");
        checkoutPage.enterLastName("Mercer");
        checkoutPage.enterPostalCode("94105");
        checkoutPage.clickContinue();
    }

}