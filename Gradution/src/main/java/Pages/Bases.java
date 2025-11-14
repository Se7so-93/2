package Pages;

import net.bytebuddy.asm.Advice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.security.PublicKey;

public class Bases {

    public static WebDriver Chrome;

    public static void openbrowser(String Url){

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        WebDriver Chrome = new ChromeDriver(options);
        Chrome.get(Url);
        Bases.Chrome=Chrome;
        Bases.Chrome.manage().window().maximize();
    }

    public static void closebroser(){
        Chrome.close();
    }


}

