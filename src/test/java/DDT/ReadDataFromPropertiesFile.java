package DDT;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ReadDataFromPropertiesFile {
    String url;

    public static void main(String[] args) throws Throwable{
        FileInputStream fis=new FileInputStream("./src/test/resources/Commondata.Properties");
        Properties prop=new Properties();
        prop.load(fis);
String Browser= prop.getProperty("Browser");
String url=prop.getProperty("url");
String Username=prop.getProperty("Username");
String Password=prop.getProperty("Password");
        System.out.println(Browser);
        System.out.println(url);

        WebDriver driver=null;
        if(Browser.equals("Chrome"))
        {
            ChromeOptions settings=new ChromeOptions();
            Map<String,Object>prefs=new HashMap<>();
            prefs.put("profile.password_manager_leak_detection",false);
            settings.setExperimentalOption("prefs",prefs);
            driver=new ChromeDriver(settings);
        }
        else if (Browser.equals("Edge"))
        {
            driver=new EdgeDriver();
        } else if (Browser.equals("Firefox")) {
            driver=new FirefoxDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
        driver.findElement(By.id("username")).sendKeys(Username);
        driver.findElement(By.id("inputPassword")).sendKeys(Password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}
