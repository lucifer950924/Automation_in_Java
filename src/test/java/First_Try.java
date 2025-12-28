import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.lang.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;
import pageObjects.pageObjects;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import page.page;

public class First_Try{
    public static String currDirectory = System.getProperty("user.dir");
    static {System.setProperty("webdriver.edge.driver",currDirectory + "\\drivers\\msedgedriver.exe");}
    public static WebDriver driver = new EdgeDriver();
    public static pageObjects PO = new pageObjects();
    public static page Page = new page();
    @Test(enabled=true)
    public void LaunchABrowser(){
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10),Duration.ofSeconds(10));
        WebElement titlePage = PO.getPObyClass(driver,"title");
        wait.until(ExpectedConditions.visibilityOf(titlePage));
    }
    @Test(enabled = true)
    public void completeTheForm(){
        try {
            Page.inputTextByID(driver,"name","Mike");
            Page.inputTextByID(driver,"email","Mike@test.com");
            Page.inputTextByID(driver,"phone","123456");
            Page.inputTextByID(driver,"textarea","ABC Street");
            Page.clickElementByText(driver,"Male");;
            Page.clickElementByText(driver,"Sunday");
            Page.clickElementByText(driver,"Monday");
            Page.selectValueFromDropdownByID(driver,"country","india");
        }catch(NoSuchElementException e){
            System.out.println("Element not found");
        }catch (TimeoutException e){
            System.out.println("Timed out");
        }catch(StaleElementReferenceException e){
            System.out.println("Stale Element");
        }catch (Exception e){
            System.out.println("Unknown Exception");
        }
    }
}






