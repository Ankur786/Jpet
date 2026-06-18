package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class SeleniumGridDemo {
    public static void main(String[] args) throws Exception {

        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new RemoteWebDriver(
                new URL("http://localhost:4444/wd/hub"), options);

        driver.get("https://www.google.com");

        System.out.println(driver.getTitle());

        driver.quit();
    }
}