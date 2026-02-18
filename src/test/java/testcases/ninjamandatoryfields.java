package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class ninjamandatoryfields {

    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            System.out.println("===== Test Started =====");

            ChromeOptions options = new ChromeOptions();
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("profile.password_manager_leak_detection", false);
            options.setExperimentalOption("prefs", prefs);

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            driver.get("http://49.249.28.218:8098/");
            System.out.println("Ninja CRM opened");

            // Login
            driver.findElement(By.id("username")).sendKeys("rmgyantra");
            driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            System.out.println("Login successful");

            // Products
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[text()='Products']"))).click();
            System.out.println("Products clicked");

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class,'btn-info')]"))).click();
            System.out.println("Add Product clicked");

            // Mandatory fields
            String productName = "cellphone";

            driver.findElement(By.name("productName")).sendKeys(productName);
            driver.findElement(By.name("quantity")).sendKeys("1");

            new Select(driver.findElement(By.name("productCategory"))).selectByIndex(1);

            // 🔹 Clear & enter decimal price (1000–50000)
            Random random = new Random();
            double price = 1000 + (50000 - 1000) * random.nextDouble();
            price = Math.round(price * 100.0) / 100.0;

            WebElement priceField = driver.findElement(By.name("price"));
            priceField.clear();
            priceField.sendKeys(String.valueOf(price));
            System.out.println("Price entered: " + price);

            new Select(driver.findElement(By.name("vendorId"))).selectByIndex(1);

            driver.findElement(By.xpath("//button[text()='Add']")).click();
            System.out.println("Add button clicked");

            // Verification
            boolean productAdded = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//td[text()='" + productName + "']")
                    )
            ).isDisplayed();

            if (productAdded) {
                System.out.println("✅ TEST PASS: Product added successfully");
            } else {
                System.out.println("❌ TEST FAIL: Product not found");
            }

        } catch (Exception e) {
            System.out.println("❌ TEST FAILED");
            e.printStackTrace();
        } finally {
            System.out.println("===== Test Finished =====");
            // driver.quit();
        }
    }
}
