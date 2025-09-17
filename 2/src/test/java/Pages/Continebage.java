package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Continebage {
    private WebElement conbutton = Browser.chrome.findElement(By.id("continue"));
    public void Conbutton (){
        conbutton.click();
    }
}
