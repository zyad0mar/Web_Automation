package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WaitUtils {

    protected WebDriverWait wait;
    protected WebDriver driver;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement waitForElementToBeVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Reusable helper methods combining explicit wait + action
    public void click(By locator) {
        waitForElementToBeClickable(locator).click();
    }

    public void type(By locator, String text) {
        WebElement field = waitForElementToBeVisible(locator);
        if (field.getAttribute("value") != null && !field.getAttribute("value").isEmpty()) {
            field.clear();
        }
        field.sendKeys(text);
    }

    public String getText(By locator) {
        return waitForElementToBeVisible(locator).getText();
    }

    public String getAttribute(By locator, String attributeName) {
        return waitForElementToBeVisible(locator).getAttribute(attributeName);
    }

    public boolean isDisplayed(By locator) {
        return waitForElementToBeVisible(locator).isDisplayed();
    }

    public boolean isElementPresentAndDisplayed(By locator) {
        return !driver.findElements(locator).isEmpty() && driver.findElement(locator).isDisplayed();
    }

    public void selectByVisibleText(By locator, String visibleText) {
        WebElement dropdown = waitForElementToBeClickable(locator);
        new Select(dropdown).selectByVisibleText(visibleText);
    }

    public void waitForAttributeToBe(By locator, String attribute, String value) {
        wait.until(ExpectedConditions.attributeToBe(locator, attribute, value));
    }

    public void sendEscapeToActiveElement() {
        driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
    }
}
