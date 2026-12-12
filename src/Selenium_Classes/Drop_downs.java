package Selenium_Classes;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;
import java.util.List;

public class Drop_downs {

    static void main(String[] args) {
        //a[text()='Health Book']/../..//input[@value='Add to cart']

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/books");
        List<WebElement> Books = driver.findElements(By.xpath("//h2[@class='product-title']/a"));

        for(WebElement Book : Books) {
            String bookName = Book.getText();
//System.out.println(bookName.split("30")[0].trim());
            if(bookName.equals("Health Book")) {
                driver.findElement(By.xpath("//a[text()='"+ bookName +"']/../..//input[@value='Add to cart']")).click(); }
        }
    }
    //a[text()='java Book']/../..//input[@value='Add to cart']
    //100+ Health Book

    //
//    static void main(String[] args) {
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://www.amazon.in/");
//        WebElement drop_down = driver.findElement(By.id("searchDropdownBox"));
//        /*
//           1.Object Select_class
//           2.we have pass dropdown ele as arg
//           u can select ele using
//           select_by_index/select_by_text/select value attribute
//         */
//        Select select = new Select(drop_down);
//        //10 th
//        select.selectByIndex(10);
//        select.selectByValue("search-alias=fashion");
////        select.selectByVisibleText("Apps & Games");
////        select.selectByContainsVisibleText("Apps & Games");
//        String op_text = "Books";
//        List<WebElement> ops = select.getOptions();//[op1,op2....]
//        for(WebElement i : ops){//op1
//            if (i.getText().equals(op_text)){//books==Apps&games
////                select.selectByIndex(ops.indexOf(i));
//                select.selectByValue(i.getAttribute("value"));
//                break;
//            }
//        }
//        WebElement selected_op = select.getFirstSelectedOption();
//        if(selected_op.getText().equals(op_text)){
//            System.out.println("Pass");
//        }
//        else{
//            System.out.println("Fail");
//        }
//
//        if(select.isMultiple()) {
//            select.deselectByIndex(11);
//        }
//        else{
//            System.out.println("it is single select dropdrown");
//        }
//    }
}