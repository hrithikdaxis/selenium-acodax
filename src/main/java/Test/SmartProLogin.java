package Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class SmartProLogin {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();

        try {
            // 1️⃣ Go to login page
            driver.get("https://smartpro.axisproerp.com/login");

            // 2️⃣ Login
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter Username']")))
                    .sendKeys("dms_admin");
            driver.findElement(By.xpath("//input[@placeholder='Enter Password']")).sendKeys("123456");
            driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
            System.out.println("Login attempted.");

            // 3️⃣ Wait for Request menu and click
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Request']"))).click();
            System.out.println("Navigated to Request section.");

            // 4️⃣ Wait for Customer dropdown input to appear
            WebElement customerDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'react-select__control')]")));
            customerDropdown.click();

            // 5️⃣ Enter customer name into the input (adjust if needed)
            WebElement input = driver.findElement(By.xpath("//div[contains(@class,'react-select__menu')]//input | //input[@id='react-select-11-input']"));
            input.sendKeys("Y P C RECREATIONAL SERVICES");
            Thread.sleep(1000); // wait for dropdown options to load
            input.sendKeys(Keys.ENTER); // select first match

            System.out.println("Customer selected from dropdown.");

            // ✅ You can now continue with clicking "PROCEED" or other actions

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
