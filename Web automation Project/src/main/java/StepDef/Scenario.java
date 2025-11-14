package StepDef;

import Pages.Bases;
import Pages.Sleep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;


public class Scenario {

    @Given("user open login page")
    public static void loginpage2() {
        Bases.openbrowser("https://www.saucedemo.com/");
    }
    @When("user logs in with Uname {string} and Pword {string}")
    public static void loginwithaccount(String user, String pass) {
        Bases.Chrome.findElement(By.id("user-name")).sendKeys(user);
        Bases.Chrome.findElement(By.id("password")).sendKeys(pass);
        Bases.Chrome.findElement(By.id("login-button")).click();
    }
@Then("User redirect to the products page and add it's first product")
    public static void Step1() {
        //Step 1: Add First Product to Cart
        Bases.Chrome.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Bases.Chrome.findElement(By.id("shopping_cart_container")).click();
        Bases.Chrome.findElement(By.id("continue-shopping")).click();
    }
@And("User add it's second product")
    public static void Step2() {
        //Step 2: Add Second Product to Cart //Step 3: Verify Total Price Calculation
        Bases.Chrome.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
        Bases.Chrome.findElement(By.id("shopping_cart_container")).click();
    }
@And("User proceed to checkout")
    public static void Step4() {
        //Step 4: Proceed to Checkout
        Bases.Chrome.findElement(By.id("checkout")).click();
        Bases.Chrome.findElement(By.id("first-name")).sendKeys("Hussein");
        Bases.Chrome.findElement(By.id("last-name")).sendKeys("Gamal");
        Bases.Chrome.findElement(By.id("postal-code")).sendKeys("5555");
        Bases.Chrome.findElement(By.id("continue")).click();
        Bases.Chrome.findElement(By.id("finish")).click();
        Bases.Chrome.findElement(By.id("back-to-products")).click();
    }
@And("user logout successfully after purchasing")
    public static void Step5() throws InterruptedException {
        //Step 5: Verify Logout Functionality
        Bases.Chrome.findElement(By.id("react-burger-menu-btn")).click();
        Sleep.sleep(2000);
        Bases.Chrome.findElement(By.id("logout_sidebar_link")).click();
        Sleep.sleep(2000);
        Bases.closebroser();

    }
}






