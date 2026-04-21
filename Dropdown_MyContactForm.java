package MyContactForm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class Dropdown_MyContactForm {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.mycontactform.com/samples.php");

        WebElement canadianProvinces =
                driver.findElement(By.id("q10"));

        Select dropdown = new Select(canadianProvinces);

        // Select by visible text
        dropdown.selectByVisibleText("Yukon");

        // driver.quit(); // optional
    }
}
