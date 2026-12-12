package Selenium_Classes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Actions_class {

    static void main(String[] args) {
        // https://www.browserstack.com/
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        /*driver.get("https://www.browserstack.com/");
        WebElement mouse_over_ele = driver.findElement(By.id("developers-dd-toggle"));

        Actions actions = new Actions(driver);
        actions.moveToElement(mouse_over_ele).perform();
        driver.findElement(By.xpath("(//span[text()='Support'])[1]")).click();
        */
/*
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        WebElement right_click_ele = driver.findElement(By.xpath("//span[text()='right click me']"));
        Actions actions = new Actions(driver);
        actions.contextClick(right_click_ele).perform();
        driver.findElement(By.xpath("//span[text()='Edit']")).click();

*/
//        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
//        WebElement double_click_ele = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
//        Actions actions = new Actions(driver);
//        actions.doubleClick(double_click_ele).perform();
//       System.out.println(driver.switchTo().alert().getText());
//

        driver.get("https://demo.guru99.com/test/drag_drop.html");
        WebElement drag_ele = driver.findElement(By.xpath("(//a[@class='button button-orange'])[5]"));
        WebElement drop_ele = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));

        Actions actions = new Actions(driver);
        actions.dragAndDrop(drag_ele,drop_ele).perform();

//        Actions :--> mousehover/rightclick/double/droganddrop/keybord


    }
}