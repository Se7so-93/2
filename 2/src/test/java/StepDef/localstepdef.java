package StepDef;

import Pages.Browser;
import Pages.Cart;
import Pages.Login;
import Pages.Products;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.testng.asserts.SoftAssert;
public class localstepdef {

    Login login;
SoftAssert softAssert=new SoftAssert();

    @Given("user has an account")
    public void openpge(){

        login=new Login();
    }
@When("user logs in with Username {string} and Password {string}")
    public void userdata(String Username,String Password){
        login.User(Username);
        login.Pass(Password);
        login.Loginin();
    }

    @Then ("User should redirect ot the products page")
    public void Productspage(){
        String Actual= Browser.chrome.getCurrentUrl();
        String Current="https://www.saucedemo.com/inventory.htm";
        softAssert.assertEquals(Actual,Current,"User didn't login successfully");

    }
@Then ("User should see an error message {string}")
    public void Error(String expectedmessage){
String Actualmessage = Browser.chrome.findElement(By.xpath("//h3[@data-test=\"error\"]")).getText();
softAssert.assertEquals(expectedmessage,Actualmessage);
    }

@And("user add products to cart")
    public void addproduct() throws InterruptedException {
        Thread.sleep(2000);
        Products products=new Products();
        products.Product1();
        products.Product2();
        System.out.println("step passed: Products add to cart");
    }
    @And("user go to cart bage")
public void gotocart(){
        Cart cart=new Cart();
        cart.Cartbox();
    System.out.println("cart page passed");
    softAssert.assertAll();
}


}
