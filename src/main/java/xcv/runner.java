package xcv;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features= {"./features"},glue= {"step"},monochrome=true)
public class runner extends AbstractTestNGCucumberTests {
	

}
