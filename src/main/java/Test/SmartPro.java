package Test;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SmartPro {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Step 1: Login
            driver.get("https://smartpro.axisproerp.com/login");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']"))).sendKeys("dms_admin");
            driver.findElement(By.xpath("//input[@type='password']")).sendKeys("123456");
            driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

            wait.until(ExpectedConditions.urlContains("dashboard"));

            // Step 2: Go to Dependant module
            driver.get("https://smartpro.axisproerp.com/common-menu/sub-module?module-id=21&module-name=Dependant");

            // Step 3: Click "+ ADD DEPENDANT"
            WebElement addDependantBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'ADD DEPENDANT')]")));
            addDependantBtn.click();

            // Step 4: Wait for the form to load
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'ADD DEPENDANT')]")));

            // Step 5: Enter Name
            WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Enter Name']")));
            nameField.sendKeys("Test Dependant");

            // Step 6: Document Type dropdown
            WebElement docTypeDropdown = driver.findElement(By.xpath("//select[contains(@class,'form-select')]"));
            Select docTypeSelect = new Select(docTypeDropdown);
            docTypeSelect.selectByIndex(1); // Change to correct index if needed

            // Step 7: Document Reference
            driver.findElement(By.xpath("//input[@placeholder='Reference']")).sendKeys("Ref-001");

            // Step 8: Issue Date and Expiry Date (use appropriate format)
            driver.findElement(By.xpath("//input[@placeholder='dd *mmm* yyyy']")).sendKeys("01 Jan 2023");
            driver.findElements(By.xpath("//input[@placeholder='dd *mmm* yyyy']")).get(1).sendKeys("01 Jan 2030");

            // Step 9: Upload Document File (change path accordingly)
            WebElement fileUpload = driver.findElement(By.xpath("//input[@type='file']"));
            fileUpload.sendKeys(new File("C:\\path\\to\\sample.pdf").getAbsolutePath());

            // Step 10: Click the green "+" to add document
            driver.findElement(By.xpath("//button[contains(@class,'btn-success')]")).click();

            // Step 11: Save
            WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Save')]")));
            saveBtn.click();

            System.out.println("✅ Dependant added successfully.");

        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
        }
    }
}
 