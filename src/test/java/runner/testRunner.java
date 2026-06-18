package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions (
        features = "src/test/resources/features/cart.feature",
        glue = "stepDefinition",
        monochrome = true,
        plugin = {"pretty","summary"}
)

public class testRunner extends AbstractTestNGCucumberTests {
}
