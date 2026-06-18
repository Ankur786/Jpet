package TestNG;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class dataProviderDemo {

    @Test(dataProvider = "LoginData")
    public void f(String username, String password) {
        System.out.println("username: " + username
                + " Password: " + password);
    }

    @DataProvider(name = "LoginData")
    public Object[][] LoginData() {
        return new Object[][]{
                new Object[]{"Admin", "admin123"}, // pass
                new Object[]{"Admin", "wrongpwd"}, // fail
                new Object[]{"WrongUser", "admin123"}, // fail
        };
    }
}