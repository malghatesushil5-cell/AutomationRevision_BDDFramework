package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:\\Users\\malgh\\IdeaProjects\\AutomationRevision_BDDFramework\\src\\test\\java\\Features\\Ex1_LoginToApp.feature",
         glue =  "Steps"
)

public class Sample_Runner extends AbstractTestNGCucumberTests
{
}
