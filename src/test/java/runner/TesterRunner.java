package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/Tester.feature",
        glue = "stepDef",
        monochrome = true,
        tags = "@regression or @smoke"
)
public class TesterRunner {
}