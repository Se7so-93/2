import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StepDefCheckout {

    @BeforeMethod
    public void chekout(){
        Browser.OpenBrowser("https://www.saucedemo.com/");
        Login login = new Login();
        login.User("standard_user");
        login.Pass("secret_sauce");
        login.Loginin();
        Products products =new Products();
        products.Product1();
        products.Product2();
        Cart cart=new Cart();
        cart.Cartbox();
        Checkoutbutton checkoutbutton =new Checkoutbutton();
        checkoutbutton.Checkbutton();

    }

    @Test
public void validcheckout(){
CheckoutPage checkoutPage=new CheckoutPage();
checkoutPage.Firstname("Hussein");
checkoutPage.Lastname("Gamal");
checkoutPage.zipcode("66666");
Continebage continebage=new Continebage();
continebage.Conbutton();

    }


    @AfterMethod
    public void end(){
        Browser.CloseBrowser();
    }
}
