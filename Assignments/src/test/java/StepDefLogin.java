import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StepDefLogin {

@BeforeMethod
    public void start(){
    Browser.OpenBrowser("https://www.saucedemo.com/");

}

@Test

public void validtest(){
    Login login = new Login();
    login.User("standard_user");
    login.Pass("secret_sauce");
    login.Loginin();
}
    @Test
public void invalidtest1(){
    Login login = new Login();
    login.User("standard_user");
    login.Pass("1234567");
    login.Loginin();
}
    @Test
public void invalidtest2(){
    Login login = new Login();
    login.User("Hussein");
    login.Pass("secret_sauce");
    login.Loginin();
}

@AfterMethod
    public  void end(){
    Browser.CloseBrowser();
}


    }

