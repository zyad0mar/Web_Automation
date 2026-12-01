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
    // Verify Checkout Information Page Elements
    @Test
    public void verifyCheckoutInformationPage() {

        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        // Verify Page Title
        Assert.assertEquals(checkoutInformationPage.getPageTitle(), "Checkout: Your Information");
        System.out.println("Page Title: Passed");

        // Verify Input Fields
        Assert.assertTrue(checkoutInformationPage.isFirstNameDisplayed());
        System.out.println("First Name Field: Passed");

        Assert.assertTrue(checkoutInformationPage.isLastNameDisplayed());
        System.out.println("Last Name Field: Passed");

        Assert.assertTrue(checkoutInformationPage.isPostalCodeDisplayed());
        System.out.println("Postal Code Field: Passed");

        // Verify Buttons
        Assert.assertTrue(checkoutInformationPage.isContinueButtonDisplayed());
        System.out.println("Continue Button: Passed");

        Assert.assertTrue(checkoutInformationPage.isCancelButtonDisplayed());
        System.out.println("Cancel Button: Passed");
    }

    // Verify Checkout Information with Valid Data
    @Test
    public void verifyCheckoutWithValidData() {

        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        // Enter Valid Checkout Information
        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);
        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.enterPostalCode("94105");
        // Continue to Checkout Overview
        checkoutInformationPage.clickContinue();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        System.out.println("Checkout Overview Navigation: Passed");
    }

    // Verify First Name Required Validation
    @Test
    public void verifyFirstNameRequired() {

        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        // Enter Last Name and Postal Code
        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.enterPostalCode("94105");

        // Continue to Checkout Overview
        checkoutInformationPage.clickContinue();

        // Verify Error Message
        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: First Name is required"
        );
        System.out.println("First Name Required Validation: Passed");
    }


    // Verify Last Name Required
    @Test
    public void verifyLastNameRequired() {

        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        // Enter First Name and Postal Code
        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterPostalCode("94105");

        // Click Continue
        checkoutInformationPage.clickContinue();

        // Verify Error Message
        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: Last Name is required"
        );

        System.out.println("Last Name Required Validation: Passed");
    }

    //Verify Postal Code Required

    @Test
    public void verifyPostalCodeRequired() {

        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        // Enter First Name and Last Name
        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterLastName("Mercer");

        // Click Continue
        checkoutInformationPage.clickContinue();

        // Verify Error Message
        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: Postal Code is required"
        );

        System.out.println("Postal Code Required Validation: Passed");
    }

    //Verify All Fields Required
    @Test
    public void verifyAllFieldsRequired(){
        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);
        // Click Continue
        checkoutInformationPage.clickContinue();

        // Verify Error Message
        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: First Name is required"
        );
        System.out.println("All Fields Required Validation: Passed");

    }


    // Verify Error Message Dismissal
    @Test
    public void verifyErrorMessageDismissal() {

        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage =
                new CheckoutInformationPage(driver);

        // Trigger Validation Error
        checkoutInformationPage.clickContinue();

        // Verify Error Message Is Displayed
        Assert.assertTrue(checkoutInformationPage.getErrorMessage().contains("First Name is required"));
        System.out.println("Error Message Displayed: Passed");

        // Dismiss Error Message
        checkoutInformationPage.clickErrorDismissButton();

        // Verify Error Message Is Hidden
        Assert.assertFalse(checkoutInformationPage.isErrorMessageDisplayed());
        System.out.println("Error Message Dismissal: Passed");
    }

    // Navigate to Checkout Information Page
    private void navigateToCheckoutInformation() {

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Add product to cart
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        // Navigate to Cart
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();
    }
}