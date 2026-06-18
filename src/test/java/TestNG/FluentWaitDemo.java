package TestNG;

import Utils.baseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class FluentWaitDemo extends baseClass {

    //Extent Reports and Extent Test
    ExtentReports extent;
    ExtentTest test;

    // Initializing the Extent report before the entire test suite starts
    @BeforeSuite
    public void setupReport() {
        extent = baseClass.getReprortInstanceOrangeHRMS();
    }

    // Launching the browser once before running all the test methods
    @Parameters(value = {"browser"})
    @BeforeClass
    public void CallingBrowser(String browser) {
        invokeBrowser(browser);
    }

    //Creating New test entry in the report
    @BeforeMethod
    public void createTest() {
        test = extent.createTest("OrangeHRMS Fluent Wait Test");
    }

    // here we make testcase and also implementing the FluentWait
    @Test
    public void orangeHRMSWithFluentWait() throws InterruptedException, IOException {
        // calling data.properties to get the data for username and password
        FileInputStream fis = new FileInputStream("./src/test/java/Utils/data.properties");
        Properties prop = new Properties();//properties object
        prop.load(fis);


        // Opening OrangeHRMS
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test.pass("Opening URL");


        // Enter Username and Password
        driver.findElement(By.name("username")).sendKeys(prop.getProperty("userName"));
        driver.findElement(By.name("password")).sendKeys(prop.getProperty("password"));
        test.pass("Login Credentials with: "+ prop.getProperty("userName") + "/" + prop.getProperty("password"));
        WebElement loginbtn = driver.findElement(By.xpath("//button[@type='submit']"));
        test.pass("Details are filled Successfully");
        screenShot();
        loginbtn.click();
        System.out.println("We are on the Dashboard...");
        test.pass("We are on the dashboard");


        // Now we are implementing Fluent Wait
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15)).pollingEvery(Duration.ofSeconds(10));
        WebElement dropdownMenu = wait.until(driver -> driver.findElement
                (By.xpath("//p[@class='oxd-userdropdown-name']")));
        dropdownMenu.click();
        test.pass("Dropdown Menu checked..");
        screenShot();


        // Targeting Logout Button to check Logout button is working or not
        WebElement logoutBtn = wait.until(driver -> driver.findElement(By.linkText("Logout")));
        logoutBtn.click();
        test.pass("logout button worked perfectly...");
        System.out.println("We are successfully Logged out...");
    }

    // handling test results after every test executions
    @AfterMethod
    public void tearDown(ITestResult result) throws IOException {
        if(result.getStatus() == ITestResult.FAILURE){
            test.fail("Test Failed");
            screenShot();
        }
    }

    // after executing all test methods we are just closing the browser
    @AfterClass
    public void CloseBrowser() throws InterruptedException {
        closeBrowser();
    }

    // Finalizing and flushing the report after entire test suite execution
    @AfterSuite
    public void closeReport(){
        extent.flush();
    }
}