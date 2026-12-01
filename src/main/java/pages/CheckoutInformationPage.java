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
<<<<<<< HEAD
    private final By errorDismissButton = By.cssSelector(".error-button svg.fa-xmark");
=======
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72

    private final By pageTitle = By.className("title");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    // Checkout information methods

<<<<<<< HEAD
=======
    // Enter first name
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
    public void enterFirstName(String firstName) {

        WebElement field = waitForElementToBeVisible(firstNameField);
        if (!field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(firstName);
    }

<<<<<<< HEAD
=======
    // Enter last name
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
    public void enterLastName(String lastName) {

        WebElement field = waitForElementToBeVisible(lastNameField);
        if (!field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(lastName);
    }

<<<<<<< HEAD
=======
    // Enter postal code
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
    public void enterPostalCode(String postalCode) {

        WebElement field = waitForElementToBeVisible(postalCodeField);
        if (!field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(postalCode);
    }

<<<<<<< HEAD
=======
    // Click Continue button
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
    public void clickContinue() {
        waitForElementToBeClickable(continueButton).click();
    }

<<<<<<< HEAD
=======
    // Click Cancel button
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
    public void clickCancel() {
        waitForElementToBeClickable(cancelButton).click();
    }

<<<<<<< HEAD
    public void clickErrorDismissButton() {
        waitForElementToBeClickable(errorDismissButton).click();
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElements(errorMessage).size() > 0 && driver.findElement(errorMessage).isDisplayed();
    }

=======
    // Get page title
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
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

<<<<<<< HEAD
=======
    // Get error message
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
    public String getErrorMessage() {
        return waitForElementToBeVisible(errorMessage).getText();
    }

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }
}