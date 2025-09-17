package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Products {

   private WebElement Prod1 = Browser.chrome.findElement(By.id("add-to-cart-sauce-labs-backpack"));
   private WebElement Prod2 = Browser.chrome.findElement(By.id("add-to-cart-sauce-labs-bike-light"));

 public void Product1(){
     Prod1.click();
 }
 public void Product2(){
     Prod2.click();

 }

}
