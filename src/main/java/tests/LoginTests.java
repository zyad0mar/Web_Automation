package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    public void validLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void invalidLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("wrong_pass");
        loginPage.clickLogin();
        String actualError = loginPage.actualError();
        Assert.assertTrue(actualError.contains("Username and password do not match any user in this service"));
    }

    @Test
    public void emptyUsername(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        String actualError = loginPage.actualError();
        Assert.assertEquals(actualError, "Epic sadface: Username is required");
    }

    @Test
    public void emptyPassword(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.clickLogin();
        String actualError = loginPage.actualError();
        Assert.assertEquals(actualError, "Epic sadface: Password is required");
    }

    @Test
    public void emptyLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();
        String actualError = loginPage.actualError();
        Assert.assertEquals(actualError, "Epic sadface: Username is required");
    }
    @Test
    public void loginProblemUser(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("problem_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
    @Test
    public void loginPerformanceGlitchUser(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("performance_glitch_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
    @Test
    public void loginErrorAndVisualUser(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("error_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.clickMenuButton();
        inventoryPage.clickLogout();
        loginPage.enterUsername("visual_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
    @Test
    public void loginKeyboardNavigation(){
        LoginPage loginPage = new LoginPage(driver);
        driver.findElement(By.tagName("body")).sendKeys(Keys.TAB);
        loginPage.enterUsername("standard_user");
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        loginPage.enterPassword("secret_sauce");
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }
    @Test
    public void loginUnauthenticatedAccess(){
        LoginPage loginPage = new LoginPage(driver);
        driver.get("https://www.saucedemo.com/inventory.html");
        String actualError = loginPage.actualError();
        Assert.assertTrue(actualError.contains("You can only access '/inventory.html' when you are logged in."));
    }

    @Test
    public void loginCaseSensitivity() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("Standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        String actualError = loginPage.actualError();
        Assert.assertTrue(actualError.contains("Username and password do not match any user in this service"));

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("Secret_sauce");
        loginPage.clickLogin();
        Assert.assertTrue(actualError.contains("Username and password do not match any user in this service"));
    }
    @Test
    public void loginWhitespaceHandling() {
        LoginPage loginPage = new LoginPage(driver);

        String[][] cases = {
                {" standard_user", "secret_sauce"},
                {"standard_user ", "secret_sauce"},
                {"standard_user", " secret_sauce"},
                {"standard_user", "secret_sauce "}
        };

        for (String[] item : cases) {
            loginPage.enterUsername(item[0]);
            loginPage.enterPassword(item[1]);
            loginPage.clickLogin();

            String actualError = loginPage.actualError();

            Assert.assertTrue(actualError.contains(
                    "Username and password do not match any user in this service"));
        }
    }
}