package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutOverviewPage extends WaitUtils {

    // Checkout OverView locators
    private final By pageTitle = By.className("title");
    private final By productName = By.className("inventory_item_name");
    private final By productDescription = By.className("inventory_item_desc");
    private final By productPrice = By.className("inventory_item_price");
    private final By paymentInfo = By.cssSelector("[data-test='payment-info-value']");
    private final By shippingInfo = By.cssSelector("[data-test='shipping-info-value']");
    private final By itemTotal = By.cssSelector("[data-test='subtotal-label']");
    private final By tax = By.cssSelector("[data-test='tax-label']");
    private final By total = By.cssSelector("[data-test='total-label']");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");

    // Checkout Overview Methods locators
    public String getPageTitle() {
        return waitForElementToBeVisible(pageTitle).getText();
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

    public void clickCancel() {
        waitForElementToBeClickable(cancelButton).click();
    }

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

}
