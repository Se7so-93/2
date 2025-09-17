import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.channels.AsynchronousCloseException;
import java.sql.Driver;

public class automationexercise
{
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://automationexercise.com/login");
        driver.manage().window().maximize();
       driver.findElement(By.xpath("//input[@placeholder=\"Name\"]")).sendKeys("Husseinga93");
        driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]")).sendKeys("Husseinga1993@gmail.com");

        driver.findElement((By.xpath("//button[text()='Signup']"))).click();
        driver.findElement(By.id("id_gender1")).click();
        driver.findElement(By.id("password")).sendKeys("12345678");
        driver.findElement(By.id("first_name")).sendKeys("Hussein");
        driver.findElement(By.id("last_name")).sendKeys("Gamal");
       driver.findElement(By.id("days")).sendKeys("9");
       driver.findElement(By.id("months")).sendKeys("January");
       driver.findElement(By.id("years")).sendKeys("1993");
       driver.findElement(By.xpath("//label[@for=\"newsletter\"]")).click();
       driver.findElement(By.id("company")).sendKeys("MTS");
       driver.findElement(By.id("address1")).sendKeys("Suez");
       driver.findElement(By.id("country")).sendKeys("United States");
       driver.findElement(By.id("state")).sendKeys("Suez");
       driver.findElement(By.id("city")).sendKeys("Suez");
driver.findElement(By.id("zipcode")).sendKeys("44444");
driver.findElement(By.id("mobile_number")).sendKeys("01007521622");
driver.findElement(By.xpath("//button[@data-qa=\"create-account\"]")).click();
        driver.findElement(By.xpath("//a[@data-qa=\"continue-button\"]")).click();

        WebDriver driver1 = new ChromeDriver();
        driver1.get("https://www.google.com/");
        driver1.manage().window().maximize();
        driver1.findElement(By.id("APjFqb")).sendKeys("chat gpt");
        driver1.findElement(By.xpath("//input[@value=\"Google Search\"]")).click();







    }
}
