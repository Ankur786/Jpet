package PageObjectModelDemo;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.*;

import RediffPage.OrangeHRMHomePage;
import RediffPage.RediffLoginPage;
import Utils.baseClass;

import java.io.IOException;

public class Redshift1 extends baseClass {
    private static final Logger log = LoggerFactory.getLogger(Redshift1.class);
    OrangeHRMHomePage rhp;
    RediffLoginPage rlp;
    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void setUpReport() {
        extent = baseClass.getReprortInstanceOrangeHRMSPageFactory();
        log.info("Extent Report initialized");
    }

    @Parameters(value = {"browser"})
    @BeforeClass
    public void CallingBrowser(String browser){
        invokeBrowser(browser);
        log.info("Browser launched: " + browser);
    }

    @BeforeMethod
    public void createTest(){
        test = extent.createTest("OrangeHRMS Test");
        log.info("Test started");
    }

    @Test
    public void OrangeHRMSTC1() throws InterruptedException, IOException {

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        log.info("Opened URL");

        rlp = new RediffLoginPage(driver);

        rlp.userName().sendKeys("Admin");
        rlp.password().sendKeys("admin123");

        log.info("Entered credentials");
        test.pass("Credentials entered");

        WebElement loginbtn = driver.findElement(By.xpath("//button[@type='submit']"));

        screenShot();
        log.info("Screenshot taken before login");

        Thread.sleep(2000);
        loginbtn.click();

        log.info("Clicked login button");
        test.pass("Login clicked");

        Thread.sleep(3000);
        screenShot();

        log.info("Dashboard screenshot taken");
    }



    @AfterMethod
    public void tearDown(ITestResult result) throws IOException {
        if(result.getStatus() == ITestResult.FAILURE){
            log.error("Test Failed");
            test.fail("Test Failed");
            screenShot();
        }
    }

    @AfterClass
    public void CloseBrowser() throws InterruptedException {
        closeBrowser();
        log.info("Browser closed");
    }

    @AfterSuite
    public void closeReport(){
        extent.flush();
        log.info("Report flushed");
    }
}