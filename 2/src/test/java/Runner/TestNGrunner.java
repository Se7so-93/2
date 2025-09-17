package Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

    @CucumberOptions(
            features = "src/test/resources/Features",
            glue = {"StepDef"},
            plugin = {"io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm"},
            monochrome = true,
            tags = "@regression"
    )
    public class TestNGrunner extends AbstractTestNGCucumberTests {
    }

