package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Finish {

    private WebElement finbutton = Browser.chrome.findElement(By.id("finish"));
    public void FinishButton(){
        finbutton.click();
    }

}
