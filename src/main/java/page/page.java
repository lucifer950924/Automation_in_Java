package page;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.pageObjects;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.ArrayList;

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
    public void clickElementByID(WebDriver driver,String id){
        WebElement element = driver.findElement(By.id(id));
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        element.click();

    }

    public void actOnAlertByID(WebDriver driver,String id,String action){
        WebElement element = driver.findElement(By.id(id));
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        element.click();
        Alert alert = driver.switchTo().alert();
        if(action.equalsIgnoreCase("accept")){
            alert.accept();

        }else if(action.equalsIgnoreCase("dismiss")){
            alert.dismiss();
        }

    }

    public void actOnAlertByText(WebDriver driver,String text,String action){
        WebElement element = driver.findElement(By.xpath("//*[text()='"+text+"']"));
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        element.click();
        Alert alert = driver.switchTo().alert();
        if(action.equalsIgnoreCase("accept")){
            alert.accept();
        }else if(action.equalsIgnoreCase("dismiss")){
            alert.dismiss();
        }
    }

    public void enterTextandActOnAlert(WebDriver driver,String id,String action,String textIn){
        WebElement element = driver.findElement(By.id(id));
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        element.click();
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(textIn);
        if(action.equalsIgnoreCase("accept")){
            alert.accept();
        }else if(action.equalsIgnoreCase("dismiss")){
            alert.dismiss();
        }
    }
    public void switchToTheLastWindow(WebDriver driver,String closeAction){
        String parentWindow = driver.getWindowHandle();
        ArrayList<String> listWindows = this.getPresentWindowsASList(driver,parentWindow);
        driver.switchTo().window(listWindows.get(listWindows.size()-1));
        if(closeAction.equalsIgnoreCase("yes")){
            driver.close();
            new WebDriverWait(driver,Duration.ofSeconds(10)).until(value -> driver.getWindowHandles().contains(parentWindow));
            driver.switchTo().window(parentWindow);
        }


    }
    public ArrayList<String> getPresentWindowsASList(WebDriver driver,String parentWindow){
        ArrayList<String> listOfWindows = new ArrayList<>();

        new WebDriverWait(driver, Duration.ofSeconds(10)).until(value -> driver.getWindowHandles().size() > 1);
        for(String handle:driver.getWindowHandles()){
            if(!handle.equals(parentWindow)){
                listOfWindows.add(handle);
            }

        }
        return listOfWindows;
    }
    public ArrayList<String> getTitleOfOpenedWindows(WebDriver driver){
        ArrayList<String> listOfWindowsTitle = new ArrayList<>();
        String parentWindow = driver.getWindowHandle();
        new WebDriverWait(driver,Duration.ofSeconds(10)).until(value -> driver.getWindowHandles().size() > 1);
        for(String handle:driver.getWindowHandles()){
            if(!handle.equals(parentWindow)){
                driver.switchTo().window(handle);
                listOfWindowsTitle.add(driver.getTitle());
            }
        }
        return listOfWindowsTitle;
    }

    public void hoverOverElementsByText(WebDriver driver,String text){
        new WebDriverWait(driver,Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//[text()='"+text+"']"))));
        WebElement element = driver.findElement(By.xpath("//[text()='"+text+"']"));
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }
}
