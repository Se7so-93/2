package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Cart {

  private   WebElement box = Browser.chrome.findElement(By.xpath("//a[@data-test=\"shopping-cart-link\"]"));

    public void Cartbox() {
        box.click();
    }

}
