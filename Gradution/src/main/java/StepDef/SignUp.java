package StepDef;
import Pages.Bases;
import Pages.Sleep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;


public class SignUp {
    public static void main(String[] args) throws InterruptedException {

      Bases.openbrowser("https://www.saucedemo.com/");

       //Scenario 1
        Bases.Chrome.findElement(By.id("user-name")).sendKeys("standard_user");
        Bases.Chrome.findElement(By.id("password")).sendKeys("secret_sauce");
        Bases.Chrome.findElement(By.id("login-button")).click();

        //Step 1: Add First Product to Cart
      Bases.Chrome.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
      Bases.Chrome.findElement(By.id("shopping_cart_container")).click();
      Bases.Chrome.findElement(By.id("continue-shopping")).click();

        //Step 2: Add Second Product to Cart //Step 3: Verify Total Price Calculation
      Bases.Chrome.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
      Bases.Chrome.findElement(By.id("shopping_cart_container")).click();

        //Step 4: Proceed to Checkout
      Bases.Chrome.findElement(By.id("checkout")).click();
      Bases.Chrome.findElement(By.id("first-name")).sendKeys("Hussein");
      Bases.Chrome.findElement(By.id("last-name")).sendKeys("Gamal");
      Bases.Chrome.findElement(By.id("postal-code")).sendKeys("5555");
      Bases.Chrome.findElement(By.id("continue")).click();
      Bases.Chrome.findElement(By.id("finish")).click();
      Bases.Chrome.findElement(By.id("back-to-products")).click();

        //Step 5: Verify Logout Functionality
      Bases.Chrome.findElement(By.id("react-burger-menu-btn")).click();
      Sleep.sleep(1000);
      Bases.Chrome.findElement(By.id("logout_sidebar_link")).click();

      Sleep.sleep(2000);
        Bases.closebroser();

    }
 }





