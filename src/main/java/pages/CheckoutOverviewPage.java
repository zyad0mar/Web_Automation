package pages;

<<<<<<< HEAD
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutOverviewPage extends WaitUtils {
    // Locators
    private final By pageTitle = By.className("title");

    // Methods
    public String getPageTitle() {
        return waitForElementToBeVisible(pageTitle).getText();
    }

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }
=======
public class CheckoutOverviewPage {
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
}