package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id="input-email")
    WebElement emailField;

    @FindBy(id="input-password")
    WebElement passwordField;

    @FindBy(xpath = "//input[@value='Login']")
    WebElement loginButton;

    @FindBy(xpath="//div[@id='content']//h2[1]")
    WebElement myAccountText;

    @FindBy(linkText = "Logout")
    WebElement logout;

    public void setEmailField(String email){
        emailField.sendKeys(email);
    }

    public void setPassword(String password){
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public boolean myAccountIsPresent(){
        boolean acctPage = myAccountText.isDisplayed();
        return acctPage;
    }

    public void clickLogoutButton() {
        logout.click();
    }
}
