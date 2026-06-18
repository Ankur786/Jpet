package stepDef;

import io.cucumber.java.en.*;

public class TesterSteps {

    @Given("I am a {string} tester")
    public void i_am_a_tester(String type) {
        System.out.println("Tester type is: " + type);
    }

    @When("I apply for a job")
    public void i_apply_for_a_job() {
        System.out.println("Applying for a job...");
    }

    @Then("I got {string} paid job")
    public void i_got_paid_job(String salary) {
        System.out.println("Salary level: " + salary);
    }

    @Then("I am {string} satisfied with my salary")
    public void i_am_satisfied_with_my_salary(String satisfaction) {
        System.out.println("Satisfaction: " + satisfaction);
    }

    @Then("my parents are {string} satisfied")
    public void my_parents_are_satisfied(String parentStatus) {
        System.out.println("Parents status: " + parentStatus);
    }
}