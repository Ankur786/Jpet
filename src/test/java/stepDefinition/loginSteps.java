package stepDefinition;

import Utils.baseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class loginSteps extends baseClass {

    WebDriverWait wait;

    @Given("User is on SauceDemo Login page")
    public void loginPage(){
        Browser("chrome");
        driver.get("https://www.saucedemo.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("User enters username as {string} and {string}")
    public void loginCredentials(String name , String password){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys(password);
    }

    @And("Click login button")
    public void loginBtn(){
        driver.findElement(By.id("login-button")).click();
    }

    @Then("User should able to see {string}")
    public void result(String result){
        try{
            if(result.equalsIgnoreCase("pass")){
                wait.until(ExpectedConditions.urlContains("inventory"));
                Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
                System.out.println("Login Successful -> Result = PASS");
            }else if (result.equalsIgnoreCase("fail")) {
                Assert.fail("Invalid Credentials");
                System.out.println("Login Failed → RESULT = FAIL");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        finally {
            driver.quit();
        }
    }
}
