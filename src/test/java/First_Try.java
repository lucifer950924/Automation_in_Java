import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.lang.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;


public class First_Try{
    @Test(enabled=true)
    public void LaunchABrowser(){
        String currDirectory = System.getProperty("user.dir");
        System.setProperty("webdriver.edge.driver",currDirectory + "\\drivers\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10),Duration.ofSeconds(10));
        WebElement titlePage = driver.findElement(By.className("title"));
        wait.until(ExpectedConditions.visibilityOf(titlePage));
        driver.quit();

    }
}






