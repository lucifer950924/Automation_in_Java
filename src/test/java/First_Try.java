import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.lang.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;
import java.util.ArrayList;
import pageObjects.pageObjects;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import page.page;
import dataObjects.FirstTestCasedataObjects;


public class First_Try{
    public static String currDirectory = System.getProperty("user.dir");
    static {System.setProperty("webdriver.edge.driver",currDirectory + "\\drivers\\msedgedriver.exe");}
    public static WebDriver driver = new EdgeDriver();
    public static pageObjects PO = new pageObjects();
    public static page Page = new page();
    public static FirstTestCasedataObjects dataObjects = new FirstTestCasedataObjects();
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

            Page.inputTextByID(driver,"name",dataObjects.getName());
            Page.inputTextByID(driver,"email",dataObjects.getEmail());
            Page.inputTextByID(driver,"phone", dataObjects.getNumber());
            Page.inputTextByID(driver,"textarea", dataObjects.getAddress());
            Page.clickElementByText(driver, dataObjects.getGender());
            String[] country = dataObjects.getDays().split(",");
            for(int i=0;i<country.length;i++){
                Page.clickElementByText(driver,country[i]);
            }
            Page.selectValueFromDropdownByID(driver,"country", dataObjects.getCountry());
            Page.selectValueFromDropdownByID(driver,"colors", dataObjects.getColour());
            Page.selectValueFromDropdownByID(driver,"animals", dataObjects.getAnimal());
            Page.inputTextByID(driver,"datepicker", dataObjects.getDate1());
            Page.inputTextByID(driver,"start-date", dataObjects.getDateRangeFrom());
            Page.inputTextByID(driver,"end-date", dataObjects.getDateRangeTo());
            Page.clickElementByText(driver,"Submit");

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






