package Selenium_Classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Pop_Ups_file_auth {
    static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//       "./demo.txt" FW :--> ./testdata/demo.json
//        driver.get("https://practice.expandtesting.com/upload");
//        driver.findElement(By.id("fileInput")).sendKeys("C:/Users/Chandrashekhar/Downloads/AIFM_Assignment_Chandrashekhar_Madagundi.pdf"); // filepath
//        driver.findElement(By.id("fileSubmit")).click();
        String un = "admin";
        String pwd = "admin";
        driver.get("https://"+un+":"+pwd+"@"+"the-internet.herokuapp.com/basic_auth");
//        https://admin:admin@the-internet.herokuapp.com/basic_auth
//        fn,ph,city,reg //popup

    }
}
//