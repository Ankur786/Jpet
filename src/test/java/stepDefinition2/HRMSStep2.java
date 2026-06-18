package stepDefinition2;

import Utils.baseClass;
import stepDefinition.HRMSLoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class HRMSStep2 extends baseClass {

    HRMSLoginPage loginPage;

    @Given("User is on HRMSLogin page")
    public void user_is_on_hrms_login_page() {
        System.out.println("Browser already launched from Hooks");
    }

    @When("User enters username as {string} and {string}")
    public void user_enters_username_as_and(String name, String password) {
        loginPage = new HRMSLoginPage(driver);
        loginPage.userName(name);
        loginPage.password(password);
        loginPage.submit();
    }

    @Then("user login validation should be {string}")
    public void user_should_be_able_to_login(String result) throws InterruptedException, IOException {
        String expectedURL = "dashboard";
        Thread.sleep(3000);

        boolean isLoggedIn = driver.getCurrentUrl().contains(expectedURL);
        if (result.equalsIgnoreCase("pass")) {
            junit.framework.Assert.assertTrue(isLoggedIn);
        } else {
            screenShot();
            junit.framework.Assert.assertFalse(isLoggedIn);
        }
    }
}