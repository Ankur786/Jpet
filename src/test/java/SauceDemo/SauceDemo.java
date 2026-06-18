package SauceDemo;

import SauceDemoPages.*;
import Utils.baseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.IOException;
import java.time.Duration;

public class SauceDemo extends baseClass {
    private static final Logger log = LogManager.getLogger(SauceDemo.class);
    LoginPage lp;
    sideNavbar sn;
    LogoutButton lb;
    AddToCartButton acb;
    ShoppingCart shp;
    CheckOutPage cop;

    ExtentReports extent;
    ExtentTest test;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @BeforeSuite
    public void setUpReport() {
        extent = getReportSauceDemo();
        log.info("Extent Report initialized");
    }

    // getting data from SauceDemo.properties
    @Parameters(value = {"browser"})
    @BeforeClass
    public void CallingBrowser(String browser) throws IOException {

        SauceDemoProperties();
        prop1.getProperty("browser");
        invokeBrowser(browser);

        log.info("Browser launched: " + browser);
        log.info("Browser launched: " + browser);
    }

    @BeforeMethod
    public void createTest() {
        test = extent.createTest("SauceDemo Test");
        log.info("Test Started");
    }

    @Test
    public void SDTC1() throws IOException, InterruptedException {
        driver.get(prop1.getProperty("url"));
        log.info("Opening URL");
        lp = new LoginPage(driver);
//        lp.userName(name).sendKeys(prop1.getProperty("username"));
//        lp.password(password).sendKeys(prop1.getProperty("password"));

        log.info("Credentials Entered...");

        WebElement loginBtn = driver.findElement(By.id("login-button"));
        screenShot();
        loginBtn.click();
        log.info("Login Successfully");
        test.pass("Login Successfully ....");

        // Targeting Add to cart Button
        acb = new AddToCartButton(driver);
        acb.addToCart("sauce-labs-backpack").click();
        acb.addToCart("sauce-labs-bolt-t-shirt").click();
        screenShot();

        log.info("Adding items in Add To Cart by using Add to cart button");
        test.pass("Add to cart button checking...");

        //Targeting Shopping link button
        shp = new ShoppingCart(driver);
        WebElement shoppingCart = wait.until
                (ExpectedConditions.elementToBeClickable(shp.shoppingCartLink()));
        shoppingCart.click();
        screenShot();
        log.info("Clicking Shopping Cart button and entering the Shopping cart section");
        test.pass("Clicking Shopping cart button successfully....");

        // Clicking Checkout Button
        WebElement checkOut = wait.until(ExpectedConditions.elementToBeClickable(shp.checkOut()));
        checkOut.click();
        screenShot();
        log.info("Clicking Checkout button");
        test.pass("Clicking Checkout button successfully....");

        // Check Out Page checking
        cop = new CheckOutPage(driver);
        cop.getFirstName().sendKeys(prop1.getProperty("firstName"));
        cop.getLastName().sendKeys(prop1.getProperty("lastName"));
        cop.getZipCode().sendKeys(prop1.getProperty("postalCode"));
        screenShot();
        cop.Continue().click();
        log.info("Checking for Checkout Page with using Credentials");
        test.pass("Checkout page working Successfully");


        // targeting Side Navbar
        sn = new sideNavbar(driver);
        WebElement sideNavbar = wait.until(
                ExpectedConditions.elementToBeClickable(sn.hamburger())
        );
        sideNavbar.click();
        screenShot();
        log.info("Side navbar clicked...");
        test.pass("SideNavbar clicked successfully");



        // Targeting Logout button
        lb = new LogoutButton(driver);
        WebElement logOutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(lb.logoutBtn())
        );
        // Hover using Actions
        Actions act = new Actions(driver);
        act.moveToElement(logOutBtn).perform();
        Thread.sleep(1000); // small wait for visibility
        screenShot();
        logOutBtn.click();
        log.info("Logout Button Clicked");
        test.pass("Logout Successful");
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
