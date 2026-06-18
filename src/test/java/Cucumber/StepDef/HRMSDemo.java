package Cucumber.StepDef;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class HRMSDemo {

    WebDriver driver;
    WebDriverWait wait;

    @Given("User is on HRMSLogin page")
    public void user_is_on_hrms_login_page() {

        System.out.println("Launching browser...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("User enters username as {string} and {string}")
    public void user_enters_username_as_and(String name, String password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys(password);

        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Then("user should able to see {string}")
    public void user_should_able_to_see(String result) {

        try {
            if (result.equalsIgnoreCase("pass")) {

                // login success verify
                wait.until(ExpectedConditions.urlContains("dashboard"));
                Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));

                System.out.println("Login Successful → RESULT = PASS");

            } else if (result.equalsIgnoreCase("fail")) {
                Assert.fail("Invalid Credentials");
                System.out.println("Login Failed → RESULT = FAIL");
            }

        } finally {
            driver.quit();
        }
    }
}