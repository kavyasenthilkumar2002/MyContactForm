package MyContactForm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected_Checkbox_MyContactForm {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.mycontactform.com/samples.php");

        WebElement checkBox = driver.findElement(By.xpath("//input[@value='Yes']"));


        if (checkBox.isSelected()) {
            System.out.println("Checkbox is SELECTED");
        } else {
            System.out.println("Checkbox is NOT selected");
        }

        // driver.quit(); // optional
    }
}
