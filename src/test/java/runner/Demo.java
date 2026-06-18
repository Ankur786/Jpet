package runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
        features = "src/test/resources/features/hrms.feature",
        glue={"stepDefinition2", "hooks"},
        tags = "@smoke",
        plugin= {"pretty","html:target/HRMS2.html"}
)
public class Demo extends AbstractTestNGCucumberTests{

}
