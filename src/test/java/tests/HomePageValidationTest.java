package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HomePageValidationTest {

    @Test
    public void verifyHomePageTitle_HardAssert() {
        String actualTitle = "MyShop - Home";
        String expectedTitle = "MyShop - Dashboard";
        System.out.println("Start Hard Assert test...");
        Assert.assertEquals(actualTitle, expectedTitle, "Title mismatch!");
        System.out.println("This line will NOT execute because assertion failed.");
    }

    @Test
    public void verifyUIElements_SoftAssert() {
        SoftAssert softAssert = new SoftAssert();

        boolean logoVisible = true;
        String buttonText = "Buy Now";
        boolean footerLinkVisible = false; // sengaja false

        System.out.println("Start Soft Assert test...");
        softAssert.assertTrue(logoVisible, "Logo is not visible");
        softAssert.assertEquals(buttonText, "Buy Now", "Button text mismatch");
        softAssert.assertTrue(footerLinkVisible, "Footer link missing");

        System.out.println("Even though one assertion failed, test still continues...");
        softAssert.assertAll();
    }
}
