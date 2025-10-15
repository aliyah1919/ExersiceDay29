package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class ProductFeatureTest {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(groups = {"smoke"})
    public void verifyProductCanBeViewed() {
        System.out.println("Smoke Test: Verify product can be viewed.");
    }

    @Test(groups = {"regression"})
    public void verifyProductCanBeAddedToCart() {
        System.out.println("Regression Test: Verify product can be added to cart.");
    }

    @Test(groups = {"smoke", "regression"})
    public void verifyProductCanBeRemovedFromCart() {
        System.out.println("Both Smoke and Regression: Verify product can be removed from cart.");
    }
}
