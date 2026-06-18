package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/java/resources/features/hrms.feature",
        glue="stepDefinition2", monochrome=true,
        plugin= {"pretty","html:target/HRMS2.html"}

)

public class HRMRunner extends AbstractTestNGCucumberTests{

}
