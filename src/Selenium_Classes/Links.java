package Selenium_Classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class Links {

    static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.letskodeit.com/practice");
        driver.findElement(By.id("hide-textbox")).click();
        driver.findElement(By.id("displayed-text")).sendKeys("Mahi");
        //JS code(JavascriptExc Interface)
//        driver.get("https://demo.guru99.com/test/guru99home/");
////        driver.switchTo().frame("a077aa5e");
//        WebElement fe = driver.findElement(By.id("a077aa5e"));
//        driver.switchTo().frame(fe);
//        driver.findElement(By.xpath("//img[@src='Jmeter720.png']")).click();
//        driver.switchTo().defaultContent();
//        driver.findElement(By.id("philadelphia-field-email")).sendKeys("abc@gmail.com");

        // hello i am java
        // {hello = 5 , i = 1, am = 2 , java = 4}

        /*
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.amazon.in/");

        List<WebElement> links_webeles = driver.findElements(By.xpath("//a"));
        int count = 0;
        for(WebElement link_webele : links_webeles){
           String link = link_webele.getAttribute("href");
           System.out.println(link);//Tell
            if(link == null || link.isEmpty() || link.contains("javascript") ){
                System.out.println("link is empty");
                continue;
            }
//            link:-->String (url)
            URL url = new URL(link);
            HttpURLConnection conn = (HttpURLConnection)url.openConnection();
            conn.connect();
            int rc = conn.getResponseCode();
            if(rc>400){
                System.out.println(link + " not working " + rc);
                count ++;
            }
            else{
                System.out.println(link + " working " + rc);
            }


        }
        System.out.println("no of links not working is " + count);
    // link is null or empty or js :--> n/w then i throw the exp

*/

    }
}