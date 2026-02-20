package testcases;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class CreateCampaignWithStatus {

    public static void main(String[] args) {

        /* ---------- Test Data ---------- */
        String url = "http://49.249.28.218:8098/";
        String username = "rmgyantra";
        String password = "rmgy@9999";
        String campaignName = "Q1_Automation";
        String targetSize = "25";
        String campaignStatus = "In Progress"; // example: Planned / In Progress / Completed

        /* ---------- Browser Setup ---------- */
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        /* ---------- Login ---------- */
        driver.get(url);
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("inputPassword")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        /* ---------- Create Campaign ---------- */
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Create Campaign']"))).click();

        driver.findElement(By.name("campaignName")).sendKeys(campaignName);

        WebElement targetField = driver.findElement(By.name("targetSize"));
        targetField.clear();
        targetField.sendKeys(targetSize);

        /* ---------- Select Status ---------- */
        WebElement statusDropdown = driver.findElement(By.name("campaignStatus"));
        Select select = new Select(statusDropdown);
        select.selectByVisibleText(campaignStatus);

        /* ---------- Submit ---------- */
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Create Campaign']"))).click();

        /* ---------- Validation ---------- */
        By toastLocator = By.xpath("//div[@role='alert']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));

        String toastMsg = driver.findElement(toastLocator).getText();
        System.out.println("Toast message: " + toastMsg);

        if (toastMsg.contains(campaignName)) {
            System.out.println("✅ Campaign created with status: " + campaignStatus);
        } else {
            System.out.println("❌ Campaign creation failed");
        }

        /* ---------- Logout ---------- */
        WebElement userIcon = driver.findElement(By.xpath("//div[@class='user-icon']"));
        Actions act = new Actions(driver);
        act.moveToElement(userIcon).perform();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='dropdown-item logout']"))).click();

        driver.quit();
    }
}

/*import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class CreateCampaignWithStatus {
        public static void main(String[] args) {
        try {
            /*ChromeOptions settings=new ChromeOptions();
            Map<String,Object> prefs=new HashMap<>();
            prefs.put("",false);
            ChromeOptions settings = new ChromeOptions();
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("profile.password_manager_leak_detection", false);
            settings.setExperimentalOption("prefs", prefs);
            WebDriver driver=new ChromeDriver(settings);
          //  WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            driver.get("http://49.249.28.218:8098/");
            //login
            driver.findElement(By.id("//input[@id='username']")).sendKeys("rmgyantra");
            driver.findElement(By.id("//input[@id='inputPassword']")).sendKeys("rmgy@9999");
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            //create campaign with status

            driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
            driver.findElement(By.name("campaignName")).sendKeys("Qspi05");
            //input[@name='campaignStatus']
            driver.findElement(By.name("campaignStatus")).sendKeys("active");
            WebElement size= driver.findElement(By.name("targetSize"));
            size.clear();
            size.sendKeys("25");
            driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}*/