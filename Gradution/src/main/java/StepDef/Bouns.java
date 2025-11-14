package StepDef;

import Pages.Bases;
import Pages.Sleep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

public class Bouns extends Bases {

        //Invalid Login Credentials & Locked-Out User
        @Given("user has an account")
        public void Negative1 () {

            Bases.openbrowser("https://www.saucedemo.com/");
        }

        @When("user logs in with Username {string} and Password {string}")
        public void Negative10 (String User, String Pass){
            Bases.Chrome.findElement(By.id("user-name")).sendKeys(User);
            Bases.Chrome.findElement(By.id("password")).sendKeys(Pass);
            Bases.Chrome.findElement(By.id("login-button")).click();
        }

        @Then("User shouldn't redirect ot the products page")
        public void Negative100 () throws InterruptedException {
            Sleep.sleep(2000);
            Bases.closebroser();
        }


        //Checkout with Missing Information
         @Given("user has account")
        public static void Negative2 () {

            Bases.openbrowser("https://www.saucedemo.com/");
        }

         @Then("User should redirect to the products page and choose product")
        public static void Negative20 () {
            Bases.Chrome.manage().window().maximize();
            Bases.Chrome.findElement(By.id("user-name")).sendKeys("standard_user");
            Bases.Chrome.findElement(By.id("password")).sendKeys("secret_sauce");
            Bases.Chrome.findElement(By.id("login-button")).click();
            Bases.Chrome.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            Bases.Chrome.findElement(By.id("shopping_cart_container")).click();
            Bases.Chrome.findElement(By.id("checkout")).click();
            Bases.Chrome.findElement(By.id("first-name")).sendKeys("");
            Bases.Chrome.findElement(By.id("last-name")).sendKeys("Gamal");
            Bases.Chrome.findElement(By.id("postal-code")).sendKeys("5555");
            Bases.Chrome.findElement(By.id("continue")).click();
        }

         @And("checkout with missing data")
        public static void Negative200 () throws InterruptedException {
            Sleep.sleep(200);
            Bases.closebroser();
        }

        public static void Negative4 () throws InterruptedException {

            //Remove Item from Cart
            Bases.openbrowser("https://www.saucedemo.com/");
            Bases.Chrome.manage().window().maximize();
            Bases.Chrome.findElement(By.id("user-name")).sendKeys("standard_user");
            Bases.Chrome.findElement(By.id("password")).sendKeys("secret_sauce");
            Bases.Chrome.findElement(By.id("login-button")).click();
            Bases.Chrome.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            Bases.Chrome.findElement(By.id("remove-sauce-labs-backpack")).click();
            Bases.Chrome.findElement(By.id("continue")).click();
            Sleep.sleep(200);
            Bases.closebroser();

        }

    }

