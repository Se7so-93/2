package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CheckoutPage {

 private    WebElement fristname = Browser.chrome.findElement(By.id("first-name"));
  private   WebElement lasatname = Browser.chrome.findElement(By.id("last-name"));
   private WebElement Zipcode = Browser.chrome.findElement(By.id("postal-code"));



    public void Firstname(String Fname) {
        fristname.sendKeys(Fname);
    }
     public void Lastname(String Lname) {
         lasatname.sendKeys(Lname);
     }
      public void zipcode(String Zcode) {
          Zipcode.sendKeys(Zcode);
      }


}
