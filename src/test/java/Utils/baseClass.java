package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class baseClass {

    public static WebDriver driver;

    //invoke the browser
    public static void invokeBrowser(String browser)
    {
        if(browser.equalsIgnoreCase("Chrome"))
        {
            //invoke chrome browser
            //System.setProperty("webdriver.chrome.driver","D:\\Automation\\dependency\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();//maximize the window
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//            List<WebElement> Suggest = driver.findElements(By.xpath("//nav[@aria-label='Top languages']"));
//            for(WebElement names : Suggest){
//                String texts = names.getText();
//                System.out.println(texts);
//            }
        }
        else if(browser.equalsIgnoreCase("EDGE"))
        {
            //invoke edge browser
            //System.setProperty("webdriver.chrome.driver","D:\\Automation\\dependency\\chromedriver.exe");
            driver = new EdgeDriver();
            driver.manage().window().maximize();//maximize the window
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        else if(browser.equalsIgnoreCase("firefox"))
        {
            //invoke firefox browser
            //System.setProperty("webdriver.chrome.driver","D:\\Automation\\dependency\\chromedriver.exe");
            driver = new FirefoxDriver();
            //driver.manage().window().maximize();//maximize the window
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
    }

    public static String screenShot() throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String path = "./screenShots/" + "screenshot-" + System.currentTimeMillis() + ".png";
        File dest = new File(path);
        Files.copy(src.toPath(), dest.toPath());
        return path;
    }


    //close browser
    public static void closeBrowser() throws InterruptedException
    {
        Thread.sleep(2000);
        driver.quit();
    }

    // creating report Extent Report
    public static ExtentReports extent;
    public static ExtentReports getReprortInstanceOrangeHRMS() {
        if (extent == null) {
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("./Reports/OrangeHRMS.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Ankur");
            extent.setSystemInfo("Environment", "Stage");
        }
        return extent;
    }


    public static ExtentReports getReprortInstanceOrangeHRMSPageFactory() {
        if (extent == null) {
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("./Reports/OrangeHRMSPageFactory.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Ankur");
            extent.setSystemInfo("Environment", "Stage");
        }
        return extent;
    }

    public static ExtentReports getReportSauceDemo() {
        if (extent == null) {
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("./Reports/getReportSauceDemo.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Ankur");
            extent.setSystemInfo("Environment", "Stage");
        }
        return extent;
    }


    public Properties prop;
    public Properties loadProperties() throws IOException {
        prop = new Properties();

        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir") + "/src/test/java/Utils/data.properties"
        );
        prop.load(fis);
        return prop;
    }

    public Properties prop1;
    public Properties SauceDemoProperties() throws IOException {
        prop1 = new Properties();

        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir") + "/src/test/java/Utils/SauceDemo.properties"
        );
        prop1.load(fis);
        return prop1;
    }

    public static void Browser(String browser) {
        if (driver == null) {
            if (browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                System.out.println("Browser launched");
            }
        } else {
            System.out.println("Browser already running");
        }
    }

}