package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.InventoryPage;
import pages.LoginPage;
<<<<<<< HEAD
import pages.CheckoutOverviewPage;
=======
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72

public class CheckoutTests extends BaseTest {

    // ==================== Checkout Information ====================
<<<<<<< HEAD
    @Test
    public void verifyCheckoutInformationPage() {

=======
    // Verify Checkout Information Page Elements
    @Test
    public void verifyCheckoutInformationPage() {

        // Navigate to Checkout Information Page
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        navigateToCheckoutInformation();

        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

<<<<<<< HEAD
        Assert.assertEquals(checkoutInformationPage.getPageTitle(), "Checkout: Your Information");
        System.out.println("Page Title: Passed");

=======
        // Verify Page Title
        Assert.assertEquals(checkoutInformationPage.getPageTitle(), "Checkout: Your Information");
        System.out.println("Page Title: Passed");

        // Verify Input Fields
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        Assert.assertTrue(checkoutInformationPage.isFirstNameDisplayed());
        System.out.println("First Name Field: Passed");

        Assert.assertTrue(checkoutInformationPage.isLastNameDisplayed());
        System.out.println("Last Name Field: Passed");

        Assert.assertTrue(checkoutInformationPage.isPostalCodeDisplayed());
        System.out.println("Postal Code Field: Passed");

<<<<<<< HEAD
=======
        // Verify Buttons
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        Assert.assertTrue(checkoutInformationPage.isContinueButtonDisplayed());
        System.out.println("Continue Button: Passed");

        Assert.assertTrue(checkoutInformationPage.isCancelButtonDisplayed());
        System.out.println("Cancel Button: Passed");
    }

<<<<<<< HEAD
    @Test
    public void verifyCheckoutWithValidData() {

        navigateToCheckoutInformation();

=======
    // Verify Checkout Information with Valid Data
    @Test
    public void verifyCheckoutWithValidData() {

        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        // Enter Valid Checkout Information
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);
        checkoutInformationPage.enterFirstName("Alex");
        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.enterPostalCode("94105");
<<<<<<< HEAD
=======
        // Continue to Checkout Overview
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        checkoutInformationPage.clickContinue();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        System.out.println("Checkout Overview Navigation: Passed");
    }

<<<<<<< HEAD
    @Test
    public void verifyFirstNameRequired() {

        navigateToCheckoutInformation();

=======
    // Verify First Name Required Validation
    @Test
    public void verifyFirstNameRequired() {

        // Navigate to Checkout Information Page
        navigateToCheckoutInformation();

        // Enter Last Name and Postal Code
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        CheckoutInformationPage checkoutInformationPage = new CheckoutInformationPage(driver);

        checkoutInformationPage.enterLastName("Mercer");
        checkoutInformationPage.enterPostalCode("94105");
<<<<<<< HEAD
        checkoutInformationPage.clickContinue();

=======

        // Continue to Checkout Overview
        checkoutInformationPage.clickContinue();

        // Verify Error Message
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        Assert.assertEquals(
                checkoutInformationPage.getErrorMessage(),
                "Error: First Name is required"
        );
        System.out.println("First Name Required Validation: Passed");
    }

<<<<<<< HEAD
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

=======
    // Navigate to Checkout Information Page
    private void navigateToCheckoutInformation() {

        // Login
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

<<<<<<< HEAD
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

=======
        // Add product to cart
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        // Navigate to Cart
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
