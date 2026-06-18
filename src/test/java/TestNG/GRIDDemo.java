package TestNG;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class GRIDDemo {
    WebDriver driver;

    @Test
    public void TC2() throws MalformedURLException {
        ChromeOptions options = new ChromeOptions();
        //options.setCapability("BrowserName", "Chrome");
        driver = new RemoteWebDriver(new URL(" http://10.33.208.246:4444"), options);
        //driver = new ChromeDriver(options);
        driver.get("https://login.salesforce.com/");
        //print the title of the page
        System.out.println(driver.getTitle());
    }

    @Test
    public void gridDemo3() throws MalformedURLException {
        // GRID Demo
        EdgeOptions options = new EdgeOptions();
        //options.setCapability("BrowserName", "Edge");
        driver = new RemoteWebDriver(new URL(" http://10.33.208.246:4444"), options);
        driver.get("http://www.rediff.com");
        System.out.println(driver.getTitle());
    }
}