
package Selenium_Classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.time.format.DateTimeFormatter;

public class Pop_ups {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jqueryui.com/datepicker/");
        driver.switchTo().frame(0);
        String userMonth = "October 2025"; //
        String userDate = "26";
        DateTimeFormatter formater = DateTimeFormatter.ofPattern("MMMM yyyy"); //
        YearMonth user_Date_for = YearMonth.parse(userMonth, formater); //2025-04
        driver.findElement(By.id("datepicker")).click();
        while(true){
            String cmy = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
            YearMonth cmyf = YearMonth.parse(cmy, formater);
            if(cmyf.equals(user_Date_for)){
                List<WebElement> dates_web_Ele = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//a"));
                for(WebElement d : dates_web_Ele){
                    if(d.getText().equals(userDate)){
                        d.click();
                        break;
                    }
                }
                break;
            }
            else if (user_Date_for.isAfter(cmyf)) {
                driver.findElement(By.xpath("//span[text()='Next']")).click();
                Thread.sleep(4000);
            }
            else {
                driver.findElement(By.xpath("//span[text()='Prev']")).click();
                Thread.sleep(4000);
            }
        }




// sep 2026 < dec 2026 > jan 2027

        LocalDate cd = LocalDate.now(); // yyyy-mm-dd
        System.out.println(cd);











        // 2026 if user 2025  2027





//
//        // Switch to iframe
//        driver.switchTo().frame(0);
//
//        // Click date picker
//        driver.findElement(By.id("datepicker")).click();
//
//        String userMonth = "April 2027";
//        String userDate = "26";
//
//        while (true) {
//            // Get current month and year
//            String currentMonth = driver.findElement(
//                    By.xpath("//div[@class='ui-datepicker-title']")
//            ).getText();
//            System.out.println("Current Month: " + currentMonth);
//            // Check requested month
//            if (currentMonth.equals(userMonth)) {
//                List<WebElement> dates = driver.findElements(
//                        By.xpath("//table[@class='ui-datepicker-calendar']//a")
//                );
//                for (WebElement date : dates) {
//                    if (date.getText().equals(userDate)) {
//                        date.click();
//                        System.out.println("Date Selected: " + userDate);
//                        break;
//                    }
//                }
//                break;
//            }
//            // Move to next month
//            driver.findElement(
//                    By.xpath("//span[text()='Next']")
//            ).click();
//        }
//
//        driver.switchTo().defaultContent();
//
//        // driver.quit();
    }
}