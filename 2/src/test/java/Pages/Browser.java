package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser {

public static WebDriver chrome;
       // public static WebDriver chrome = new ChromeDriver();

        public static void OpenBrowser(String Url){
            WebDriver chrome = new ChromeDriver();
            chrome.get(Url);
            Browser.chrome= chrome;

        }
        public static void CloseBrowser(){
            chrome.quit();
        }



}
