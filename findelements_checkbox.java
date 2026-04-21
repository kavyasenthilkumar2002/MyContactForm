package MyContactForm;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findelements_checkbox {

    public static void main(String[] args) {

       
        System.setProperty("webdriver.chrome.driver",
                "C:\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.mycontactform.com/samples.php");

        // Find all checkboxes
        List<WebElement> allCheck =
                driver.findElements(By.xpath("//input[@type='checkbox']"));

        // Select all checkboxes
        for (WebElement single : allCheck) {

            if (!single.isSelected()) {
                single.click();
            }

            System.out.println("Checkbox selected: " + single.isSelected());
        }

        // Wait to see result
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit();
    }
}
