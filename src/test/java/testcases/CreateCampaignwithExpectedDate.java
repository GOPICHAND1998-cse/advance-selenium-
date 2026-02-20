package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.time.DateTimeException;
import java.time.Duration;
import java.util.*;

public class CreateCampaignwithExpectedDate {
    public static void main(String[] args) {
        try {
            //ChromeOptions settings = new ChromeOptions();
           // Map<String, Object> prefs = new HashMap<>();
            //prefs.put("", false);
            ChromeOptions settings = new ChromeOptions();
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("profile.password_manager_leak_detection", false);
            settings.setExperimentalOption("prefs", prefs);
            WebDriver driver=new ChromeDriver(settings);
         //   WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
            driver.get("http://49.249.28.218:8098/");
            //login
            driver.findElement(By.id("username")).sendKeys("rmgyantra");
            driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
            driver.findElement(By.xpath("//button[@type='submit']")).click();
//data picker
            Date date=new Date();
            SimpleDateFormat sim=new SimpleDateFormat("dd-mm-yyyy");
            sim.format(date);
            Calendar cal=sim.getCalendar();
            cal.add(Calendar.DAY_OF_MONTH,30);
            String datereq=sim.format(cal.getTime());
Random rand=new Random();
int count=rand.nextInt(500);
            //create campiagn
            driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
            driver.findElement(By.name("campaignName")).sendKeys("tester14");
            //input[@name='campaignStatus']
            driver.findElement(By.name("campaignStatus")).sendKeys("active");
            WebElement size = driver.findElement(By.name("targetSize"));
            size.clear();
            size.sendKeys("30");
            driver.findElement(By.name("expectedCloseDate")).sendKeys(datereq);
            Thread.sleep(3000);
            driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

            //validation
            WebElement toastmsg=driver.findElement(By.xpath(""));
            WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(toastmsg));

            String msg=toastmsg.getText();
           // if(msg.contains(camp))
        } catch (Exception e) {
            e.printStackTrace();
        }
        }
    }