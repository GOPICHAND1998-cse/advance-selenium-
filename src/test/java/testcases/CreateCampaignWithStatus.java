package testcases;

import org.openqa.selenium.By;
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
            prefs.put("",false);*/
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
            driver.findElement(By.name("campaignName")).sendKeys("Qspi02");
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
}