package testBase;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testUtils.BaseUtils;
import testUtils.ExcelUtils;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AccountRegistrationTest extends BaseClass{

    String[][] loginSet;

    @Test
    public String[][] VerifySuccessfulAccountRegistration() {
        try {
            HomePage hp = new HomePage(driver);
            hp.clickRegister();
            System.out.println("click register");

            AccountRegistrationPage ar = new AccountRegistrationPage(driver);
            BaseUtils bu = new BaseUtils();
            System.out.println("set values");

            ar.setFirstName(bu.generateName());
            ar.setLastName(bu.generateName());
            String email = bu.generateEmail();
            ar.setEmail(email);
            ar.setTelephone(bu.generateTelephone());

            String password = bu.generatePassword();
            ar.setPassword(password);
            ar.setConfirm_password(password);

            ar.clickCheckbox();
            ar.clickConfirm();

            String confirmMessage = ar.getConfirmMessage();
            Assert.assertEquals(confirmMessage, "Your Account Has Been Created!");
            System.out.println(confirmMessage);

            loginSet = new String[1][2];
            loginSet[0][0] = email;
            loginSet[0][1] = password;

            System.out.println(loginSet[0][0]);
            System.out.println(loginSet[0][1]);


        } catch (Exception e) {
          //  logger.error("Error in VerifySuccessfulAccountRegistration");
          //  logger.info(e.getStackTrace().toString());
            System.out.println(e.getStackTrace().toString());
        }
        return loginSet;
    }

    @Test
    public void writeRegisteredEmailsToExcel(){
        String filepath = prop.getProperty("writingExcelPath");
        ExcelUtils eu = new ExcelUtils(filepath);
        //String filePath="C:\\Users\\User\\intellij-workspace\\TutorialsNinjaProject\\testData\\RegisteredEmails.xlsx";
        try {
            loginSet = VerifySuccessfulAccountRegistration();
            for(int i=0;i<loginSet.length;i++){
                for(int j=0; j<loginSet[i].length; j++){
                    String data = loginSet[i][j];
                    eu.writingToExcel(filepath, "NewlyRegisteredEmails", i, j, data);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
