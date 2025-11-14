package Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/resources/Features",
        glue = {"StepDef"},
        plugin = {"io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm"},
        monochrome = true,
        tags = " @step1 or @Bonus1,2 or @Bonus3 or @Bonus4"
)
public class TestNGrunner extends AbstractTestNGCucumberTests {
}
