package TestNG;
import Utils.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import java.io.IOException;
import java.time.Duration;

public class orangeHRMS extends baseClass {
    @BeforeClass
    public void BrowserInitilize() {
        invokeBrowser("Chrome");
    }
    @Test
    @Parameters({"username", "password"})
    public void orangeHRMS(String username, String password) throws IOException, InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Correct locators
        wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("//input[@placeholder='Username']")))
                .sendKeys(username);
        wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("//input[@placeholder='Password']")))
                .sendKeys(password);
        screenShot();
        System.out.println("UserId and Password is inserted...");

        Thread.sleep(3000);

        // Click login button and then take the screenshot
        wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("//button[normalize-space()='Login']")))
                .click();
        Thread.sleep(2000);
        screenShot();
        System.out.println("Login button is clicked...");

        wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("//span[@class='oxd-userdropdown-tab']")))
                .click();
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable
                (By.linkText("Logout")))
                .click();
        screenShot();
        System.out.println("Successfully Logout");
    }
    @AfterClass
    public static void closeBrowser(){
        driver.quit();
    }
}
