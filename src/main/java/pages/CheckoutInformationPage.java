package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class CheckoutInformationPage extends WaitUtils {
    // Checkout information locators
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");

    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorDismissButton = By.cssSelector(".error-button svg.fa-xmark");

    private final By pageTitle = By.className("title");
    private final By errorMessage = By.cssSelector("[data-test='error']");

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

    public void clickCancel() {
        waitForElementToBeClickable(cancelButton).click();
    }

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

    public String getErrorMessage() {
        return waitForElementToBeVisible(errorMessage).getText();
    }

    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(errorMessage).isEmpty() && driver.findElement(errorMessage).isDisplayed();
    }

    public void clickErrorDismissButton() {
        waitForElementToBeClickable(errorDismissButton).click();
    }

    public void completeCheckoutInformation(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        clickContinue();
    }
    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }
}