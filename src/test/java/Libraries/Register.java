package Libraries;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Register {
    Properties conprop;
    WebDriver driver;
    @Test
    public void register_test() throws Throwable {
        conprop=new Properties();
        conprop.load(new FileInputStream("Register.properties"));
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(conprop.getProperty("Url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.xpath(conprop.getProperty("ObjReg"))).click();
        driver.findElement(By.xpath(conprop.getProperty("ObjName"))).sendKeys(conprop.getProperty("EnterName"));
        driver.findElement(By.xpath(conprop.getProperty("ObjNumber"))).sendKeys(conprop.getProperty("EnterCnumber"));
        driver.findElement(By.xpath(conprop.getProperty("ObjEmail"))).sendKeys(conprop.getProperty("EnterEmail"));
        driver.findElement(By.xpath(conprop.getProperty("Objpass"))).sendKeys(conprop.getProperty("EnterPass"));
        new Select(driver.findElement(By.xpath(conprop.getProperty("ObjGender")))).selectByVisibleText(conprop.getProperty("SelectGender"));
        driver.findElement(By.xpath(conprop.getProperty("ObjDOB"))).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath(conprop.getProperty("ObjDOB"))).sendKeys("EnterDod");
        driver.findElement(By.xpath(conprop.getProperty("Objcheckbox"))).click();
        driver.findElement(By.xpath(conprop.getProperty("Objregister"))).click();
        driver.quit();
    }
}
