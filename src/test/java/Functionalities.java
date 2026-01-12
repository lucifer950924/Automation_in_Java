import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import page.page;
import pageObjects.pageObjects;

import java.time.Duration;
import java.util.ArrayList;

public class Functionalities {
    public static String currDir = System.getProperty("user.dir");
    static {System.setProperty("webdriver.chrome.ChromeDriver",currDir+"//drivers//chromedriver.exe");};
    public static WebDriver driver = new ChromeDriver();
    public static page Page = new page();
    public static pageObjects PO = new pageObjects();
    static {driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));};
    @Test(enabled=true)
    public void testBrowserLaunch(){
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

    }
    @Test(dependsOnMethods={"testBrowserLaunch"})
    public void fillAllTheForms(){

        Page.actOnAlertByID(driver,"alertBtn","accept");
        Page.actOnAlertByText(driver,"Confirmation Alert","DISMISS");
        Page.enterTextandActOnAlert(driver,"promptBtn","DISMISS","Severus Snape");
        Page.clickElementByText(driver,"New Tab");
        Page.switchToTheLastWindow(driver,"Yes");
        Page.clickElementByID(driver,"PopUp");
        ArrayList<String> titles = Page.getTitleOfOpenedWindows(driver);
        System.out.println(titles);
        

    }

    public void closeBrowser(){
        driver.close();
        driver.quit();
    }

}
