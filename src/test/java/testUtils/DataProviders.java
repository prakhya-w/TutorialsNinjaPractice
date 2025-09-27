package testUtils;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    String filePath;

    @DataProvider(name="LoginData")
    public String[][] getLoginData() throws IOException {
            filePath="C:\\Users\\User\\intellij-workspace\\TutorialsNinjaProject\\testData\\RegisteredEmails.xlsx";

            ExcelUtils eu = new ExcelUtils(filePath);
            int rows = eu.getRowCount(filePath, "RegisteredEmailIDs");
            int cols = eu.getColCount(filePath, "RegisteredEmailIDs");
            System.out.println(rows +","+cols);

            String loginData[][] = new String[rows][cols];
            for(int i = 1; i <= rows; i++) {
                for(int j = 0; j < cols; j++) {
                    loginData[i-1][j] = eu.getCellData(filePath, "RegisteredEmailIDs", i, j);
                }
            }
            return loginData;
    }
}
