
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

    // Checkout OverView locators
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

    // Checkout information methods

    public void enterFirstName(String firstName) {

        WebElement field = waitForElementToBeVisible(firstNameField);
        if (!field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {

        WebElement field = waitForElementToBeVisible(lastNameField);
        if (!field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {

        WebElement field = waitForElementToBeVisible(postalCodeField);
        if (!field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(postalCode);
    }

    public void clickContinue() {
        waitForElementToBeClickable(continueButton).click();
    }

    public void clickCancelInformation() {
        waitForElementToBeClickable(cancelButton).click();
    }

    public String getInformationPageTitle() {
        return waitForElementToBeVisible(informationPageTitle).getText();
    }

    public boolean isFirstNameDisplayed() {
        return waitForElementToBeVisible(firstNameField).isDisplayed();
    }

    public boolean isLastNameDisplayed() {
        return waitForElementToBeVisible(lastNameField).isDisplayed();
    }

    public boolean isPostalCodeDisplayed() {
        return waitForElementToBeVisible(postalCodeField).isDisplayed();
    }

    public boolean isContinueButtonDisplayed() {
        return waitForElementToBeVisible(continueButton).isDisplayed();
    }

    public boolean isCancelButtonDisplayed() {
        return waitForElementToBeVisible(cancelButton).isDisplayed();
    }

    public String getErrorMessage() {
        return waitForElementToBeVisible(errorMessage).getText();
    }

    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(errorMessage).isEmpty() && driver.findElement(errorMessage).isDisplayed();
    }

    public void clickErrorDismissButton() {
        waitForElementToBeClickable(errorDismissButton).click();
    }

    // Checkout Overview Methods
    public String getOverviewPageTitle() {
        return waitForElementToBeVisible(overviewPageTitle).getText();
    }

    public String getProductName() {
        return waitForElementToBeVisible(productName).getText();
    }

    public String getProductDescription() {
        return waitForElementToBeVisible(productDescription).getText();
    }

    public String getProductPrice() {
        return waitForElementToBeVisible(productPrice).getText();
    }

    public String getPaymentInfo() {
        return waitForElementToBeVisible(paymentInfo).getText();
    }

    public String getShippingInfo() {
        return waitForElementToBeVisible(shippingInfo).getText();
    }

    public String getItemTotal() {
        return waitForElementToBeVisible(itemTotal).getText();
    }

    public String getTax() {
        return waitForElementToBeVisible(tax).getText();
    }

    public String getTotal() {
        return waitForElementToBeVisible(total).getText();
    }

    public void clickFinish() {
        waitForElementToBeClickable(finishButton).click();
    }

    public void clickCancelOverview() {
        waitForElementToBeClickable(cancelButton).click();
    }

    public String getLastNameValue() {
        return waitForElementToBeVisible(lastNameField).getAttribute("value");
    }

    // Checkout Complete Methods
    public String getCompletePageTitle() {
        return waitForElementToBeVisible(completePageTitle).getText();
    }

    public String getCompleteHeader() {
        return waitForElementToBeVisible(completeHeader).getText();
    }

    public void clickBackHome() {
        waitForElementToBeClickable(backHomeButton).click();
    }


    public CheckoutPage(WebDriver driver) {
        super(driver);
    }
}