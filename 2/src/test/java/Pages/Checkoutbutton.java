package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Checkoutbutton {

    private WebElement Checkout = Browser.chrome.findElement(By.xpath("//button[@class=\"btn btn_action btn_medium checkout_button \"]"));
    public void Checkbutton(){Checkout.click();}

}
