package TestNG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static Utils.baseClass.*;

public class ParametersDemo {
    @Parameters({"browser"})//xml
    @Test
    public void orangeDemo(String browser) throws InterruptedException {
        invokeBrowser(browser);
        driver.get("https://www.google.com");
        System.out.println("We are on the Google page...");
        closeBrowser();
    }
}
