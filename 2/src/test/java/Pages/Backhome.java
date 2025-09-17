package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Backhome

{
    private WebElement Thanks = Browser.chrome.findElement(By.id("back-to-products"));
    public void Backtohome (){
        Thanks.click();
    }
}
