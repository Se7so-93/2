package StepDef;

import Pages.Bases;
import Pages.Sleep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

public class Bonus extends Bases {

    //Bonus 1 & 2
    //Invalid Login Credentials & Locked-Out User
    @Given("user on login page")
    public void login_page1() {

        Bases.openbrowser("https://www.saucedemo.com/");
        Bases.Chrome.manage().window().maximize();
    }

    @When("user logs in with invalid Username {string} and Password {string}")
    public void Bonus1_2(String User, String Pass) {
        Bases.Chrome.findElement(By.id("user-name")).sendKeys(User);
        Bases.Chrome.findElement(By.id("password")).sendKeys(Pass);
        Bases.Chrome.findElement(By.id("login-button")).click();
    }

    @Then("User shouldn't redirect ot the products page")
    public void Exit_page() throws InterruptedException {
        Sleep.sleep(2000);
        Bases.closebroser();
    }


    //Bonus 3
    //Checkout with Missing Information
    @When("user logs in with valid Username \"standard_user\" and Password \"secret_sauce\"")
    public static void valid_login() {
        Bases.Chrome.findElement(By.id("user-name")).sendKeys("standard_user");
        Bases.Chrome.findElement(By.id("password")).sendKeys("secret_sauce");
        Bases.Chrome.findElement(By.id("login-button")).click();
    }

    @Then("User on the product page and add some products")
    public static void add_product() {
        Bases.Chrome.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Bases.Chrome.findElement(By.id("shopping_cart_container")).click();
        Bases.Chrome.findElement(By.id("checkout")).click();
    }

    @And("user go to checkout page and miss some data")
    public static void checkout_with_miss_data() throws InterruptedException {
        Bases.Chrome.findElement(By.id("first-name")).sendKeys("");
        Bases.Chrome.findElement(By.id("last-name")).sendKeys("Gamal");
        Bases.Chrome.findElement(By.id("postal-code")).sendKeys("5555");
        Bases.Chrome.findElement(By.id("continue")).click();
        Sleep.sleep(200);
        Bases.closebroser();
    }


    // Bonus 4
    //Remove Item from Cart
    @When("user logs in with valid username {string} and password {string}")
    public static void valid_login2(String username, String password){
        Bases.Chrome.findElement(By.id("user-name")).sendKeys(username);
        Bases.Chrome.findElement(By.id("password")).sendKeys(password);
        Bases.Chrome.findElement(By.id("login-button")).click();
    }

    @Then("User add product then remove")
    public static void remove_the_product() throws InterruptedException {
        Bases.Chrome.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Bases.Chrome.findElement(By.id("shopping_cart_container")).click();
        Bases.Chrome.findElement(By.id("remove-sauce-labs-backpack")).click();
        Sleep.sleep(100);
    }

    @And("user click on continue")
    public static void Exit_page2() throws InterruptedException {
        Bases.Chrome.findElement(By.id("continue-shopping")).click();
        Sleep.sleep(200);
        Bases.closebroser();
    }

}




