package TestNG;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import Utils.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PropertiesDemo extends baseClass {
    public static void main(String[] args) throws IOException, InterruptedException {
        // Read the data from properties file
        FileInputStream fis = new FileInputStream("./src/test/java/Utils/data.properties");
        Properties prop = new Properties();//properties object
        prop.load(fis);
        String browser = prop.getProperty("browser");
        System.out.println(browser);
        System.out.println(prop.getProperty("userName"));
        System.out.println(prop.getProperty("password"));
        System.out.println(prop.getProperty("url"));
        //invoke and enter the url
        invokeBrowser(browser);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(prop.getProperty("url"));
        driver.findElement(By.name("username")).sendKeys(prop.getProperty("userName"));
        screenShot();
        Thread.sleep(2000);
        driver.findElement(By.name("password")).sendKeys(prop.getProperty("password"));
        screenShot();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(2000);
        screenShot();

        // Logout part
        // User part selection
        wait.until(ExpectedConditions.elementToBeClickable(By.className("oxd-topbar-header-userarea"))).click();
        Thread.sleep(2000);
        screenShot();
        System.out.println(" User Area is clicked...");


        // Searching logout button and click to that
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Logout"))).click();
        Thread.sleep(2000);
        screenShot();
        System.out.println("Logout button is clicked...");
        Thread.sleep(2000);

        //Closing Browser
        closeBrowser();

    }
}