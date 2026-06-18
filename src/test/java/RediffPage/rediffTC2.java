package RediffPage;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import RediffPage.OrangeHRMHomePage;
import RediffPage.RediffLoginPage;
import Utils.baseClass;

public class rediffTC2 extends baseClass{
    //WebDriver driver;
    OrangeHRMHomePage rhp;
    RediffLoginPage rlpf;
    @BeforeMethod
    public void setUp()
    {
        invokeBrowser("chrome");
    }
    @Test
    public void rediffTC1() throws InterruptedException
    {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        rlpf = new RediffLoginPage(driver);//calling the home page class
        rlpf.userName().sendKeys("Admin");
        rlpf.password().sendKeys("admin123");
        Thread.sleep(2000);
    }
    @AfterMethod
    public void tearDown() throws InterruptedException
    {
        closeBrowser();
    }
}