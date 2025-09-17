package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Login
{
   private WebElement Username = Browser.chrome.findElement(By.id("user-name"));
   private WebElement PassWord = Browser.chrome.findElement(By.id("password"));
   private WebElement LoginButon = Browser.chrome.findElement(By.id("login-button"));

    public void User(String Uname){
        Username.sendKeys(Uname);
    }
    public void Pass(String Pword){
        PassWord.sendKeys(Pword);
}
    public void Loginin(){
        LoginButon.click();
}
}
