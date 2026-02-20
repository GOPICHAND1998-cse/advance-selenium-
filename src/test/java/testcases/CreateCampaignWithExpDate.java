/*package testcases;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

public class CreateCampaignWithExpDate {
    public static void main(String[] args) throws InterruptedException,Throwable {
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
            Map<String,Object> prefs=new HashMap<>();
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

        //date picker
        Date date=new Date();
        SimpleDateFormat sim=new SimpleDateFormat("dd-mm-yyyy");
        sim.format(date);
        Calendar cal=sim.getCalendar();
        cal.add(Calendar.DAY_OF_MONTH,30);
        String datereq=sim.format(cal.getTime());
        FileInputStream fis1=new FileInputStream("./src/test/resources/exceladvselelenium.xlsx");
        Workbook wb= WorkbookFactory.create(fis1);
        Sheet sh=wb.getSheet("Campaign");
        String campname=sh.getRow(1).getCell(2).getStringCellValue();
        String target=sh.getRow(1).getCell(3).getStringCellValue();
        //create campaign
        driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
        driver.findElement(By.name("campaignName")).sendKeys(campname);
        WebElement size= driver.findElement(By.name("targetSize"));
        size.clear();
        size.sendKeys(target);
        driver.findElement(By.name("expectedCloseDate")).sendKeys(datereq);
        Thread.sleep(3000);
    driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
    //validation
        //validation
        WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(toastmsg));
        String msg=toastmsg.getText();
        if(msg.contains(campname))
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
    driver.findElement(By.xpath(" //div[@class='dropdown-item logout']")).click();
    driver.quit();
    }
    }*/
    package testcases;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;

public class CreateCampaignWithExpDate {

    public static void main(String[] args) throws Exception {

        /* ---------- Read Properties ---------- */
        FileInputStream fis = new FileInputStream("./src/test/resources/Commondata.Properties");
        Properties prop = new Properties();
        prop.load(fis);

        String browser = prop.getProperty("Browser");
        String url = prop.getProperty("url");
        String username = prop.getProperty("Username");
        String password = prop.getProperty("Password");
        fis.close();

        /* ---------- Launch Browser ---------- */
        WebDriver driver;

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("profile.password_manager_leak_detection", false);
            options.setExperimentalOption("prefs", prefs);
            driver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();

        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();

        } else {
            throw new RuntimeException("Invalid browser name: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        /* ---------- Login ---------- */
        driver.get(url);
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("inputPassword")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        /* ---------- Date Calculation (FIXED) ---------- */
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 30);
        String expectedDate = sdf.format(cal.getTime());

        /* ---------- Read Excel ---------- */
        FileInputStream fis1 = new FileInputStream("./src/test/resources/exceladvselelenium.xlsx");
        Workbook wb = WorkbookFactory.create(fis1);
        Sheet sh = wb.getSheet("Campaign");

        String campaignName = sh.getRow(1).getCell(2).getStringCellValue();
        String targetSize = sh.getRow(1).getCell(3).getStringCellValue();

        wb.close();
        fis1.close();

        /* ---------- Create Campaign ---------- */
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Create Campaign']"))).click();

        driver.findElement(By.name("campaignName")).sendKeys(campaignName);

        WebElement targetField = driver.findElement(By.name("targetSize"));
        targetField.clear();
        targetField.sendKeys(targetSize);

        driver.findElement(By.name("expectedCloseDate")).sendKeys(expectedDate);

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Create Campaign']"))).click();

        /* ---------- Validation (FIXED WAIT) ---------- */
        By toastLocator = By.xpath("//div[@role='alert']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));

        String toastMsg = driver.findElement(toastLocator).getText();

        if (toastMsg.contains(campaignName)) {
            System.out.println("✅ Campaign created successfully");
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