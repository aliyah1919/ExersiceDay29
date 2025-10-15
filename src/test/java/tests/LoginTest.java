package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }

    @DataProvider(name = "loginCredentials")
    public Object[][] provideLoginData() {
        return new Object[][]{
                {"standard_user", "secret_sauce", "success"},
                {"locked_out_user", "secret_sauce", "failure"},
                {"problem_user", "secret_sauce", "success"},
                {"invalid_user", "bad_password", "failure"}
        };
    }

    @Test(dataProvider = "loginCredentials")
    public void testLoginScenarios(String username, String password, String expectedResult) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        boolean isSuccess = driver.getCurrentUrl().contains("inventory.html");
        boolean isErrorDisplayed = driver.getPageSource().contains("Epic sadface");

        if (expectedResult.equals("success")) {
            Assert.assertTrue(isSuccess, "Expected success but failed for user: " + username);
        } else {
            Assert.assertTrue(isErrorDisplayed, "Expected failure but success for user: " + username);
        }
    }
}
