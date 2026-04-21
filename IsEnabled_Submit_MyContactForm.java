package MyContactForm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled_Submit_MyContactForm {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.mycontactform.com/samples.php");

        WebElement submit = driver.findElement(By.xpath("//input[@type='submit']"));

        if (submit.isEnabled()) {
            System.out.println("Submit button is ENABLED");
        } else {
            System.out.println("Submit button is DISABLED");
        }

        // driver.quit(); // optional
    }
}
