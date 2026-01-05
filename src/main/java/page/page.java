package page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pageObjects.pageObjects;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
public class page {
    public static pageObjects PO = new pageObjects();

    public void clickElementByText(WebDriver driver,String Text){
        WebElement element = PO.getPObyText(driver,Text);
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        element.click();
    }
    public void inputTextByID(WebDriver driver,String ID,String Text){
        WebElement element = PO.getPObyID(driver,ID);
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        element.sendKeys(Text);
    }
    public void selectValueFromDropdownByID(WebDriver driver,String ID,String value){
        WebElement element = PO.getPObyID(driver,ID);
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        Select select = new Select(element);
        select.selectByValue(value);
    }
    public void inputTextByName(WebDriver driver,String name,String textIn){
        WebElement element = PO.getPObyName(driver,name);
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        element.sendKeys(textIn);
    }

}
