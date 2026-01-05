package pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class pageObjects{
    public WebElement getPObyID(WebDriver driver,String ID){
        return driver.findElement(By.id(ID));
    }
    public WebElement getPObyClass(WebDriver driver,String className){
        return driver.findElement(By.className(className));
    }
    public WebElement getPObyName(WebDriver driver,String Name){
        return driver.findElement(By.name(Name));
    }
    public WebElement getPObyText(WebDriver driver,String Text){
        return driver.findElement(By.xpath("//*[text()='" + Text + "']"));
    }
    public WebElement getPObyvalue(WebDriver driver,String value){
        return driver.findElement(By.cssSelector("[value='" + value + "']"));
    }
    public WebElement getPObyInputValue(WebDriver driver,String value){
        return driver.findElement(By.xpath("//input[@value='" + value + "']"));
    }


}