package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class CreateCampaignWithMandatoryFields {
    public static void main(String[] args) {
        //launch browser
        ChromeOptions settings = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        settings.setExperimentalOption("prefs", prefs);
        WebDriver driver=new ChromeDriver(settings);
        /*ChromeOptions settings=new ChromeOptions();
        Map<String,Object> prefs=new HashMap<>();
        prefs.put("",false);
        WebDriver driver=new ChromeDriver();*/
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
driver.get("http://49.249.28.218:8098/");
//login
driver.findElement(By.xpath("//input[@id='username']")).sendKeys("rmgyantra");
driver.findElement(By.xpath("//input[@id='inputPassword']")).sendKeys("rmgy@9999");
driver.findElement(By.xpath("//button[@type='submit']")).click();
//create campaign
driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
driver.findElement(By.name("campaignName")).sendKeys("Qspionline");
WebElement size= driver.findElement(By.name("targetSize"));
size.clear();
size.sendKeys("20");
driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
        //validation
        WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(toastmsg));
        String msg=toastmsg.getText();
        if(msg.contains("Qspi"))
        {
            System.out.println("campaign created");
        }
        else
        {
            System.out.println("not created");
        }
        driver.findElement(By.xpath("")).click();
//logout
        WebElement icon=driver.findElement(By.xpath(" //div[@class='user-icon']"));
        Actions act=new Actions(driver);
        act.moveToElement(icon).perform();
        driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
        driver.quit();
    }
}