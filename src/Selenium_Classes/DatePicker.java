
package Selenium_Classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.YearMonth;
import java.util.List;

public class DatePicker {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://jqueryui.com/datepicker/");

        // Switch to iframe
        driver.switchTo().frame(0);

        // Target date
        String inputDate = "04-12-2025";

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate targetDate =
                LocalDate.parse(inputDate, formatter);

        // Get current system date
        LocalDate currentDate = LocalDate.now();

        System.out.println("Current Date: " + currentDate);
        System.out.println("Target Date: " + targetDate);

        // Open date picker
        driver.findElement(By.id("datepicker")).click();

        // Compare month and year
        while (true) {

            String currentMonthYear = driver.findElement(
                    By.xpath("//div[@class='ui-datepicker-title']")
            ).getText();

            DateTimeFormatter monthFormatter =
                    DateTimeFormatter.ofPattern("MMMM yyyy");

            YearMonth displayedMonth = YearMonth.parse(
                    currentMonthYear, monthFormatter);

            YearMonth targetMonth =
                    YearMonth.from(targetDate);

            if (displayedMonth.equals(targetMonth)) {

                break;
            }

            if (targetMonth.isAfter(displayedMonth)) {

                // Target month is in future
                driver.findElement(
                        By.xpath("//span[text()='Next']")
                ).click();

            } else {

                // Target month is in past
                driver.findElement(
                        By.xpath("//span[text()='Prev']")
                ).click();
            }
        }

        // Select target date
        String day = String.valueOf(targetDate.getDayOfMonth());

        List<WebElement> dates = driver.findElements(
                By.xpath("//table[@class='ui-datepicker-calendar']//a")
        );

        for (WebElement date : dates) {

            if (date.getText().equals(day)) {

                date.click();

                System.out.println("Selected Date: " + targetDate);

                break;
            }
        }

        driver.switchTo().defaultContent();

        // driver.quit();
    }
}