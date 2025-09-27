package testBase;

import org.apache.commons.logging.Log;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testUtils.DataProviders;

import java.io.FileReader;
import java.io.IOException;

public class LoginPageTest extends BaseClass{

    @Test(dataProvider = "LoginData", dataProviderClass= DataProviders.class)
    public void loginPageTest(String email, String password) throws InterruptedException {
        try {
            HomePage hp = new HomePage(driver);
            hp.clickLogin();
            LoginPage lp = new LoginPage(driver);
            lp.setEmailField(email);
            lp.setPassword(password);
            System.out.println(email + " " + password);
            lp.clickLoginButton();

            if (lp.myAccountIsPresent()) {
                System.out.println("login is successful");
                Thread.sleep(3000);
                lp.clickLogoutButton();
            } else {
                System.out.println("login is unsuccessful");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
