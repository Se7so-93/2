import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StepDefProduct {

@BeforeMethod
public void Buyproducts(){
    Browser.OpenBrowser("https://www.saucedemo.com/");
    //  Login Loginin = new Login();
    Login login = new Login();
    login.User("standard_user");
    login.Pass("secret_sauce");
    login.Loginin();

}
    @Test

    public void validbuy(){
    Products products =new Products();
    products.Product1();
    products.Product2();
    Cart cart=new Cart();
    cart.Cartbox();
    Checkoutbutton checkoutbutton =new Checkoutbutton();
    checkoutbutton.Checkbutton();

    }
    @AfterMethod
    public  void end(){
        Browser.CloseBrowser();
    }
}
