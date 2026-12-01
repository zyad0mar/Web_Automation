package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests {

    @Test
    public void fristLoginTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("standard_user");

        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("secret_sauce");

        driver.findElement(loginButtonLocator).click();

        driver.quit();
    }

    @Test
    public void tcLogin02InvalidPassword() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");
        By errorLocator = By.cssSelector("h3[data-test='error']");

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("standard_user");

        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("wrong_pass");

        driver.findElement(loginButtonLocator).click();

        String actualError = driver.findElement(errorLocator).getText();
        Assert.assertTrue(actualError.contains("Username and password do not match any user in this service"));

        driver.quit();
    }

    @Test
    public void tcLogin03EmptyUsername() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");
        By errorLocator = By.cssSelector("h3[data-test='error']");

        driver.findElement(usernameLocator).clear();
        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("secret_sauce");

        driver.findElement(loginButtonLocator).click();

        String actualError = driver.findElement(errorLocator).getText();
        Assert.assertEquals(actualError, "Epic sadface: Username is required");

        driver.quit();
    }

    @Test
    public void tcLogin04EmptyPassword() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");
        By errorLocator = By.cssSelector("h3[data-test='error']");

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("standard_user");

        driver.findElement(passwordLocator).clear();
        driver.findElement(loginButtonLocator).click();

        String actualError = driver.findElement(errorLocator).getText();
        Assert.assertEquals(actualError, "Epic sadface: Password is required");

        driver.quit();
    }

    @Test
    public void tcLogin05ProblemUser() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("problem_user");

        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("secret_sauce");

        driver.findElement(loginButtonLocator).click();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        driver.quit();
    }

    @Test
    public void tcLogin06PerformanceGlitchUser() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("performance_glitch_user");

        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("secret_sauce");

        driver.findElement(loginButtonLocator).click();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        driver.quit();
    }

    @Test
    public void tcLogin07ErrorAndVisualUser() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");

        driver.get("https://www.saucedemo.com/");
        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("error_user");
        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("secret_sauce");
        driver.findElement(loginButtonLocator).click();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        driver.get("https://www.saucedemo.com/");
        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("visual_user");
        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("secret_sauce");
        driver.findElement(loginButtonLocator).click();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        driver.quit();
    }

    @Test
    public void tcLogin08KeyboardNavigation() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.tagName("body")).sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys("standard_user");

        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys("secret_sauce");

        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        driver.quit();
    }

    @Test
    public void tcLogin09UnauthenticatedAccess() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/inventory.html");

        By errorLocator = By.cssSelector("h3[data-test='error']");
        String actualError = driver.findElement(errorLocator).getText();
        Assert.assertTrue(actualError.contains("You can only access '/inventory.html' when you are logged in."));

        driver.quit();
    }

    @Test
    public void tcLogin10CaseSensitivity() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");
        By errorLocator = By.cssSelector("h3[data-test='error']");

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("Standard_User");
        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("secret_sauce");
        driver.findElement(loginButtonLocator).click();
        Assert.assertTrue(driver.findElement(errorLocator).getText().contains("Username and password do not match any user in this service"));

        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys("standard_user");
        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys("Secret_Sauce");
        driver.findElement(loginButtonLocator).click();
        Assert.assertTrue(driver.findElement(errorLocator).getText().contains("Username and password do not match any user in this service"));

        driver.quit();
    }

    @Test
    public void tcLogin11WhitespaceHandling() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        By usernameLocator = By.id("user-name");
        By passwordLocator = By.id("password");
        By loginButtonLocator = By.id("login-button");
        By errorLocator = By.cssSelector("h3[data-test='error']");

        String[][] cases = {
                {" standard_user", "secret_sauce"},
                {"standard_user ", "secret_sauce"},
                {"standard_user", " secret_sauce"},
                {"standard_user", "secret_sauce "}
        };

        for (String[] item : cases) {
            driver.findElement(usernameLocator).clear();
            driver.findElement(usernameLocator).sendKeys(item[0]);
            driver.findElement(passwordLocator).clear();
            driver.findElement(passwordLocator).sendKeys(item[1]);
            driver.findElement(loginButtonLocator).click();

            Assert.assertTrue(driver.findElement(errorLocator).getText().contains("Username and password do not match any user in this service"));
        }

        driver.quit();
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> cfd5a9fdc46c4a61dff389a301ba38367004cf72
