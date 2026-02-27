package Orange;

import Libraries.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class HRMLogin extends BaseClass {
    Properties conpro;
    @Test(priority = 1)
    public void ValidTest() throws IOException, InterruptedException {
        test.assignAuthor("Abhishek");
        conpro=new Properties();
        conpro.load(new FileInputStream("Register.properties"));
        driver.get(conpro.getProperty("Url1"));
        driver.findElement(By.xpath(conpro.getProperty("OrgUser"))).sendKeys(conpro.getProperty("User"));
        driver.findElement(By.xpath(conpro.getProperty("OrgPass"))).sendKeys(conpro.getProperty("Pass"));
        driver.findElement(By.xpath(conpro.getProperty("OrgLogin"))).click();
        String Expected="dashboard";
        String Actual = driver.getCurrentUrl();
        test.info(Expected+"-------------------------"+Actual);
        if(Actual.contains(Expected)){
            test.pass("passed");
        }else {
            test.fail("failed");
            test.addScreenCaptureFromPath("path");
        }
    }
    @Test(priority = 2)
    public void InvalidTest() throws IOException {
        test.assignAuthor("Abhishek");
        conpro=new Properties();
        conpro.load(new FileInputStream("Register.properties"));
        driver.get(conpro.getProperty("Url1"));
        driver.findElement(By.xpath(conpro.getProperty("OrgUser"))).sendKeys(conpro.getProperty("User1"));
        driver.findElement(By.xpath(conpro.getProperty("OrgPass"))).sendKeys(conpro.getProperty("Pass1"));
        driver.findElement(By.xpath(conpro.getProperty("OrgLogin"))).click();
        String Expected="dashboard";
        String Actual = driver.getCurrentUrl();
        test.info(Expected+"-------------------------"+Actual);
        if(Actual.contains(Expected)){
            test.pass("passed");
        }else {
            String Error_Message=driver.findElement(By.id("spanMessage")).getText();
            test.fail(Error_Message+"-----------------------------------"+"failed");
            test.addScreenCaptureFromPath("path");
        }
    }
}
