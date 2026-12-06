package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutPage extends WaitUtils {

    // Checkout information locators
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");

    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorDismissButton = By.cssSelector(".error-button svg.fa-xmark");

    private final By informationPageTitle = By.className("title");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    // Checkout Complete locators
    private final By completePageTitle = By.className("title");
    private final By completeHeader = By.className("complete-header");
    private final By backHomeButton = By.cssSelector(".btn.btn_primary.btn_small");

    // Checkout Overview locators
    private final By overviewPageTitle = By.className("title");
    private final By productName = By.className("inventory_item_name");
    private final By productDescription = By.className("inventory_item_desc");
    private final By productPrice = By.className("inventory_item_price");
    private final By paymentInfo = By.cssSelector("[data-test='payment-info-value']");
    private final By shippingInfo = By.cssSelector("[data-test='shipping-info-value']");
    private final By itemTotal = By.cssSelector("[data-test='subtotal-label']");
    private final By tax = By.cssSelector("[data-test='tax-label']");
    private final By total = By.cssSelector("[data-test='total-label']");
    private final By finishButton = By.id("finish");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // Checkout information methods
    public void enterFirstName(String firstName) {
        type(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        type(lastNameField, lastName);
    }

    public void enterPostalCode(String postalCode) {
        type(postalCodeField, postalCode);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void clickCancelInformation() {
        click(cancelButton);
    }

    public String getInformationPageTitle() {
        return getText(informationPageTitle);
    }

    public boolean isFirstNameDisplayed() {
        return isDisplayed(firstNameField);
    }

    public boolean isLastNameDisplayed() {
        return isDisplayed(lastNameField);
    }

    public boolean isPostalCodeDisplayed() {
        return isDisplayed(postalCodeField);
    }

    public boolean isContinueButtonDisplayed() {
        return isDisplayed(continueButton);
    }

    public boolean isCancelButtonDisplayed() {
        return isDisplayed(cancelButton);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isElementPresentAndDisplayed(errorMessage);
    }

    public void clickErrorDismissButton() {
        click(errorDismissButton);
    }

    // Checkout Overview Methods
    public String getOverviewPageTitle() {
        return getText(overviewPageTitle);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductDescription() {
        return getText(productDescription);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getPaymentInfo() {
        return getText(paymentInfo);
    }

    public String getShippingInfo() {
        return getText(shippingInfo);
    }

    public String getItemTotal() {
        return getText(itemTotal);
    }

    public String getTax() {
        return getText(tax);
    }

    public String getTotal() {
        return getText(total);
    }

    public void clickFinish() {
        click(finishButton);
    }

    public void clickCancelOverview() {
        click(cancelButton);
    }

    public String getLastNameValue() {
        return getAttribute(lastNameField, "value");
    }

    // Checkout Complete Methods
    public String getCompletePageTitle() {
        return getText(completePageTitle);
    }

    public String getCompleteHeader() {
        return getText(completeHeader);
    }

    public void clickBackHome() {
        click(backHomeButton);
    }
}
