package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath="//span[contains(text(),'My Account')]")
    WebElement myAccount;

    @FindBy(linkText="Register")
    WebElement register;

    @FindBy(linkText = "Login")
    WebElement login;

    public void clickRegister() {
        myAccount.click();
        register.click();
    }

    public void clickLogin() {
        myAccount.click();
        login.click();
    }
}
