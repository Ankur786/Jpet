package Cucumber.Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/Cucumber/Feature/HRMS.feature",
        glue = "Cucumber",
        monochrome = true,
        plugin= {"pretty","html:target/HRMS.html"}
)

public class HRMSRunner extends AbstractTestNGCucumberTests {
}