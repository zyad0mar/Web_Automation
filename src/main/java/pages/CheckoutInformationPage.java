package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutInformationPage extends WaitUtils {

    // Checkout information locators
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");

    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");

    private final By pageTitle = By.className("title");

    // Checkout information methods

    // Enter first name
    public void enterFirstName(String firstName) {
        waitForElementToBeVisible(firstNameField).sendKeys(firstName);
    }

    // Enter last name
    public void enterLastName(String lastName) {
        waitForElementToBeVisible(lastNameField).sendKeys(lastName);
    }

    // Enter postal code
    public void enterPostalCode(String postalCode) {
        waitForElementToBeVisible(postalCodeField).sendKeys(postalCode);
    }

    // Click Continue button
    public void clickContinue() {
        waitForElementToBeClickable(continueButton).click();
    }

    // Click Cancel button
    public void clickCancel() {
        waitForElementToBeClickable(cancelButton).click();
    }

    // Get page title
    public String getPageTitle() {
        return waitForElementToBeVisible(pageTitle).getText();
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

    public boolean isFirstNameEmpty() {
        return waitForElementToBeVisible(firstNameField)
                .getAttribute("value").isEmpty();
    }

    public boolean isLastNameEmpty() {
        return waitForElementToBeVisible(lastNameField)
                .getAttribute("value").isEmpty();
    }

    public boolean isPostalCodeEmpty() {
        return waitForElementToBeVisible(postalCodeField)
                .getAttribute("value").isEmpty();
    }

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }
}
