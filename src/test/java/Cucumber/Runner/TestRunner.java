package Cucumber.Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/Cucumber/Feature/Tester.feature",
        glue = "Cucumber.StepDef",
        monochrome = true,
        plugin = {"pretty"}
)

public class TestRunner extends AbstractTestNGCucumberTests {
}
