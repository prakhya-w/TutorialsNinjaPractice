package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
        // TODO Auto-generated constructor stub
    }

    @FindBy(id = "input-firstname")
    WebElement first_name;

    @FindBy(id = "input-lastname")
    WebElement last_name;

    @FindBy(id = "input-email")
    WebElement email;

    @FindBy(id = "input-telephone")
    WebElement telephone;

    @FindBy(id = "input-password")
    WebElement password;

    @FindBy(id = "input-confirm")
    WebElement confirm_password;

    @FindBy(xpath = "//input[@type='checkbox']")
    WebElement checkbox;

    @FindBy(xpath = "//input[@type='submit']")
    WebElement confirm;

    @FindBy(xpath = "//div[@id='content']//h1")
    WebElement successMessage;

    public void setFirstName(String first_name) {
        this.first_name.sendKeys(first_name);
    }

    public void setLastName(String last_name) {
        this.last_name.sendKeys(last_name);
    }

    public void setEmail(String email) {
        this.email.sendKeys(email);
    }

    public void setTelephone(String telephone) {
        this.telephone.sendKeys(telephone);
    }

    public void setPassword(String password) {
        this.password.sendKeys(password);
    }

    public void setConfirm_password(String confirm_password) {
        this.confirm_password.sendKeys(confirm_password);
    }

    public void clickCheckbox() {
        checkbox.click();
    }

    public void clickConfirm() {
        confirm.click();
    }

    public String getConfirmMessage() {
        String message = successMessage.getText();
        return message;
    }
}
