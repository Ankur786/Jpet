package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/features/sauceDemoFull.feature",
        glue="stepDef", monochrome=true,
        plugin= {"pretty","html:target/sauceDemo.html"}
)

public class sauceDemoRunner extends AbstractTestNGCucumberTests{

}
