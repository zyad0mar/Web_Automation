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

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        Assert.assertEquals(checkoutInformationPage.getPageTitle(), "Checkout: Your Information");
        Assert.assertTrue(checkoutInformationPage.isFirstNameDisplayed());
        Assert.assertTrue(checkoutInformationPage.isLastNameDisplayed());
        Assert.assertTrue(checkoutInformationPage.isPostalCodeDisplayed());
        Assert.assertTrue(checkoutInformationPage.isContinueButtonDisplayed());
        Assert.assertTrue(checkoutInformationPage.isCancelButtonDisplayed());
    }

    @Test
    public void verifyCheckoutWithValidData() {

        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);
        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.enterPostalCode("94105");
        checkoutInformationPage.clickContinue();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
    }

    @Test
    public void verifyFirstNameRequired() {

        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.enterPostalCode("94105");
        checkoutInformationPage.clickContinue();

        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: First Name is required"
        );
    }

    @Test
    public void verifyLastNameRequired() {

        navigateToCheckoutInformation();
        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterPostalCode("94105");

        checkoutInformationPage.clickContinue();
        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: Last Name is required"
        );

    }

    @Test
    public void verifyPostalCodeRequired() {

        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.clickContinue();
        Assert.assertEquals(checkoutInformationPage.getErrorMessage(), "Error: Postal Code is required");
    }

    @Test
    public void verifyAllFieldsRequired(){

        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);
        checkoutInformationPage.clickContinue();

        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: First Name is required"
        );
    }

    @Test
    public void verifyErrorMessageDismissal() {

        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(driver);

        checkoutInformationPage.clickContinue();

        Assert.assertTrue(checkoutInformationPage.getErrorMessage().contains("First Name is required"));
        checkoutInformationPage.clickErrorDismissButton();

        Assert.assertFalse(checkoutInformationPage.isErrorMessageDisplayed());
    }

    @Test
    public void verifyCancelCheckout() {
        navigateToCheckoutInformation();
        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);
        checkoutInformationPage.clickCancel();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
    }

    //Checkout Overview
    @Test
    public void verifyCheckoutOverviewPage() {

        navigateToCheckoutOverview();

        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);

        Assert.assertEquals(checkoutOverviewPage.getPageTitle(), "Checkout: Overview");
        Assert.assertEquals(checkoutOverviewPage.getProductName(), "Sauce Labs Backpack");
        Assert.assertTrue(checkoutOverviewPage.getProductDescription().contains("carry.allTheThings"));
        Assert.assertEquals(checkoutOverviewPage.getProductPrice(), "$29.99");
        Assert.assertEquals(checkoutOverviewPage.getPaymentInfo(), "SauceCard #31337");
        Assert.assertEquals(checkoutOverviewPage.getShippingInfo(), "Free Pony Express Delivery!");
        Assert.assertEquals(checkoutOverviewPage.getItemTotal(), "Item total: $29.99");
        Assert.assertEquals(checkoutOverviewPage.getTax(), "Tax: $2.40");
        Assert.assertEquals(checkoutOverviewPage.getTotal(), "Total: $32.39");
    }
    @Test
    public void verifyFinishButton() {

        navigateToCheckoutOverview();

        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.clickFinish();
        CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage(driver);
        Assert.assertEquals(checkoutCompletePage.getPageTitle(), "Checkout: Complete!");
        Assert.assertEquals(checkoutCompletePage.getCompleteHeader(), "Thank you for your order!");
    }
    @Test
    public void verifyCancelFromCheckoutOverview() {
        navigateToCheckoutOverview();
        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.clickCancel();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
    @Test
    public void verifyBackHomeAfterOrder() {
        navigateToCheckoutOverview();
        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        checkoutOverviewPage.clickFinish();
        CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage(driver);
        checkoutCompletePage.clickBackHome();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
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

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(driver);

        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.enterPostalCode("94105");
        checkoutInformationPage.clickContinue();
    }

}
