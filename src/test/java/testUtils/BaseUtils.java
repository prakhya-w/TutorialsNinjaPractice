package testUtils;

import org.apache.commons.lang3.RandomStringUtils;

public class BaseUtils {
    public String generateName() {
        String name = RandomStringUtils.randomAlphabetic(10);
        return name;
    }

    public String generateEmail() {
        String email = RandomStringUtils.randomAlphabetic(10) + "@gmail.com";
        return email;
    }

    public String generatePassword() {
        String password = RandomStringUtils.randomAlphanumeric(10);
        return password;
    }

    public String generateTelephone() {
        String phno = RandomStringUtils.randomNumeric(10);
        return phno;
    }


}
