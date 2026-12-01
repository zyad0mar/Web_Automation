package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.InventoryPage;
import pages.LoginPage;
import pages.CheckoutOverviewPage;

public class CheckoutTests extends BaseTest {

    // ==================== Checkout Information ====================
    @Test
    public void verifyCheckoutInformationPage() {

        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        Assert.assertEquals(checkoutInformationPage.getPageTitle(), "Checkout: Your Information");
        System.out.println("Page Title: Passed");

        Assert.assertTrue(checkoutInformationPage.isFirstNameDisplayed());
        System.out.println("First Name Field: Passed");

        Assert.assertTrue(checkoutInformationPage.isLastNameDisplayed());
        System.out.println("Last Name Field: Passed");

        Assert.assertTrue(checkoutInformationPage.isPostalCodeDisplayed());
        System.out.println("Postal Code Field: Passed");

        Assert.assertTrue(checkoutInformationPage.isContinueButtonDisplayed());
        System.out.println("Continue Button: Passed");

        Assert.assertTrue(checkoutInformationPage.isCancelButtonDisplayed());
        System.out.println("Cancel Button: Passed");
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
        System.out.println("Checkout Overview Navigation: Passed");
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
        System.out.println("First Name Required Validation: Passed");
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

        System.out.println("Last Name Required Validation: Passed");
    }

    @Test
    public void verifyPostalCodeRequired() {

        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.clickContinue();
        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: Postal Code is required"
        );

        System.out.println("Postal Code Required Validation: Passed");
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
        System.out.println("All Fields Required Validation: Passed");

    }

    @Test
    public void verifyErrorMessageDismissal() {

        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(driver);
        checkoutInformationPage.clickContinue();

        Assert.assertTrue(checkoutInformationPage.getErrorMessage().contains("First Name is required"));
        System.out.println("Error Message Displayed: Passed");

        checkoutInformationPage.clickErrorDismissButton();
        Assert.assertFalse(checkoutInformationPage.isErrorMessageDisplayed());
        System.out.println("Error Message Dismissal: Passed");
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
}
