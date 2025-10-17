package Cucumber;

import io.cucumber.testng.CucumberOptions; // use testng not junit
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(features = "src/test/java/Cucumber", tags = "Regression", glue = "Cucumber", monochrome = true, plugin = "html:target/cucumber.html")
public class TestNGTestRunner extends AbstractTestNGCucumberTests
{

}
