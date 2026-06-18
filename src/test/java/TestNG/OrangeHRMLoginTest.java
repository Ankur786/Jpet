package TestNG;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;

import Utils.baseClass;

public class OrangeHRMLoginTest extends baseClass {

    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getReportInstance();
    }

    @Test(dataProvider = "LoginData", dataProviderClass = dataProviderDemo.class)
    public void loginTest(String username, String password) throws IOException {

        test = extent.createTest("OrangeHRM Login Test");

        invokeBrowser("edge");
        test.info("Launching Browser");

        driver.manage().window().maximize();

        // BEST PRACTICE
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // CORRECT URL
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // WAIT for login page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        // LOGIN
        driver.findElement(By.name("username")).sendKeys(username);
        test.pass("Username Entered");

        driver.findElement(By.name("password")).sendKeys(password);
        test.pass("Password Entered");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        test.pass("Login Button Clicked");

        // VALID LOGIN CASE
        if (username.equals("Admin") && password.equals("admin123")) {

            WebElement dashboard = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6"))
            );

            String actualTitle = dashboard.getText();

            Assert.assertEquals(actualTitle, "Dashboard", "Dashboard not visible");

            test.pass("Valid Login → Dashboard Verified");

            String screenshot = ScreenshotUtil.captureScreenshot(driver, "LoginSuccess");
            test.addScreenCaptureFromPath(screenshot);
        }

        // INVALID LOGIN CASE
        else {

            WebElement error = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//p[contains(@class,'oxd-alert-content-text')]")
                    )
            );

            String actualError = error.getText();

            Assert.assertEquals(actualError, "Invalid credentials", "Error message mismatch");

            test.pass("Invalid Login → Error Verified");

            String screenshot = ScreenshotUtil.captureScreenshot(driver, "LoginFail");
            test.addScreenCaptureFromPath(screenshot);
        }
    }

    @AfterMethod
    public void tearDown(org.testng.ITestResult result) throws Exception {

        if (result.getStatus() == org.testng.ITestResult.FAILURE) {
            String screenshot = ScreenshotUtil.captureScreenshot(driver, result.getName());
            test.fail(result.getThrowable());
            test.addScreenCaptureFromPath(screenshot);
        }

        if (driver != null) {
            closeBrowser();
        }
    }
    @AfterSuite
    public void flushReport() {
        extent.flush();
    }
}