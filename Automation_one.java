import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;


public class Automation_one {
    public static void main(String[] args){
        System.setProperty("webdriver.edge.driver","C:\\Users\\death\\Desktop\\Automation_Framework\\Automation_in_Java\\drivers\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.google.com");
    }
}
