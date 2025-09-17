package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1
{
    public static void main(String[] args){

        WebDriver driver = new ChromeDriver();
        // driver.get("https://www.saucedemo.com/");
        //driver.navigate().to("https://www.saucedemo.com/");
        //driver.navigate().to("https://web.whatsapp.com/");
        //driver.navigate().to("https://play.anghami.com/home");
        //driver.navigate().back();
        //driver.navigate().back();
//driver.navigate().forward();
//driver.manage().window().maximize()
//driver.quit();

        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("standard_user");
        // driver.findElement().sendKeys("secret_sauce");
        driver.findElement(By.name("password")).sendKeys("secret_sauce");
        //  driver.findElement().click();
        driver.findElement((By.id("login-button"))).click();
    }

}
