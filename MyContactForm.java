package MyContactForm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyContactForm {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.mycontactform.com/samples.php");

        // Login fields
        driver.findElement(By.id("user")).sendKeys("Kavs");
        driver.findElement(By.id("pass")).sendKeys("varso");

        // Department checkboxes
        driver.findElement(By.xpath("//input[@value='0']")).click();
        driver.findElement(By.xpath("//input[@value='1']")).click();
        driver.findElement(By.xpath("//input[@value='2']")).click();

        // Subject & email
        driver.findElement(By.id("subject")).sendKeys("E-Commerce");
        driver.findElement(By.id("email"))
              .sendKeys("skavyasenthil2002@gmail.com");

        // Text fields
        driver.findElement(By.id("q1"))
              .sendKeys("Good Understanding");

        driver.findElement(By.id("q2"))
              .sendKeys("MyContactForm is used by E-commerce");

        // Radio button (select ONE only)
        driver.findElement(By.xpath("//input[@value='Third Option']")).click();

        // Single checkbox
        driver.findElement(By.id("q5")).click();

        // Multi-answer checkboxes
        driver.findElement(By.xpath("//input[@value='First Check Box']")).click();
        driver.findElement(By.xpath("//input[@value='Second Check Box']")).click();
        driver.findElement(By.xpath("//input[@value='Third Check Box']")).click();
        driver.findElement(By.xpath("//input[@value='Fourth Check Box']")).click();
        driver.findElement(By.xpath("//input[@value='Fifth Check Box']")).click();

        // Submit only 
       //driver.findElement(By.xpath("//input[@type='submit']")).click();

        // driver.quit(); // optional
    }
}
