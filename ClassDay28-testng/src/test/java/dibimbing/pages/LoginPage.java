package dibimbing.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage  extends  BasePage {
    private static final String URL =  "https://www.saucedemo.com/";

    @FindBy(id = "user-name")
    private WebElement userNameInput;

    @FindBy(id= "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public void navigateToSauceDemo(){
        driver.get(URL);
    }
    public void login(String username, String password){
        userNameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();
    }
}
