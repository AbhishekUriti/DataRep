package Libraries;

import org.testng.annotations.Test;

import java.io.IOException;

public class LoginTest extends BaseClass{
    BaseClass bs=new BaseClass();
    @Test
    public void verifyLogin() throws IOException, InterruptedException {
        test.assignAuthor("Abhishek");
        driver.get("https://google.com");
        String Expected="Google";
        String Actual=driver.getTitle();
        test.info(Expected+"  "+Actual);
        if(Actual.equalsIgnoreCase(Expected)){
            test.pass("Title is Matching "+Expected+"-----------------------"+Actual);
        }else {
            test.fail("Title is not matching "+Expected+"----------------------"+ Actual);
            test.addScreenCaptureFromPath("path");
        }
    }

    @Test
    public void VerifyTitle() throws IOException, InterruptedException {
        test.assignAuthor("Abhishek");
        driver.get("https://google.com");
        String Expected="Google1";
        String Actual=driver.getTitle();
        test.info(Expected+"  "+Actual);
        if(Actual.equalsIgnoreCase(Expected)){
            test.pass("Title is Matching "+Expected+"-----------------------"+Actual);
        }
        else {
            test.fail("Title is not matching "+Expected+"----------------------"+ Actual);
            test.addScreenCaptureFromPath("path");
        }
    }
}
