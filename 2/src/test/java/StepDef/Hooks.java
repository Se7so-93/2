
package StepDef;

import Pages.Browser;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void setup(){
        Browser.OpenBrowser("https://www.saucedemo.com");
    }
    @After
    public void close(){
        Browser.CloseBrowser();
    }
}
