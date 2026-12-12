package Selenium_Classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class File_down {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demowebshop.tricentis.com/");
        String fb =   driver.findElement(By.linkText("Facebook")).getAttribute("href");
        String google = driver.findElement(By.linkText("Google+")).getAttribute("href");
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(fb);
        driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("12345612");
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(google);
        driver.findElement(By.name("q")).sendKeys("Abc");

//        Set<String> winds = driver.getWindowHandles();// set of [pw,cw,cw.....]
//        System.out.println(winds);
//        for (String w : winds){//
//            driver.switchTo().window(w);
//            System.out.println(driver.getTitle());
//            Thread.sleep(1000);
//            if(driver.getTitle().equals("Google Workspace Updates: New community features for Google Chat and an update on Currents")){
//                driver.findElement(By.name("q")).sendKeys("Abc");
//            } else if (driver.getTitle().equals("NopCommerce | Facebook")) {
//                driver.findElement(By.name("(//input[@name='email'])[2]")).sendKeys("12345612");
//            }
//        }

        //3Win =>1p  2C

//        driver.findElement(By.name("q")).sendKeys("Abc"); // google
//
//        driver.findElement(By.name("email")).sendKeys("12345612"); // Fb





 /*
        String down_path = "D:/Java_Selenium/download";

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory",down_path);
//        prefs.put("safebrowsing.enabled",true);

        ChromeOptions op = new ChromeOptions();
        op.setExperimentalOption("prefs",prefs); //String , object :--> key=value , down_dir = "path"

        WebDriver driver = new ChromeDriver(op);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/download");
        WebElement ele = driver.findElement(By.linkText("asm-upload.txt"));
        String file_name = ele.getText();
        ele.click();


        Thread.sleep(10000);
        String File_path = down_path+"/"+file_name;
        // using Java u can Get a files (read and wright the txt file)
       // word/excel/json......(Apache POI)
         File file = new File(File_path);
         if(file.exists()){
             System.out.println("File down succ");
         }
         else{
             System.out.println("File not down succ");
         }




*/


    }
}