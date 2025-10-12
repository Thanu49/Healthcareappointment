package DDframework.Test;

import DDframework.Drivermanager.Driverhandle;
import DDframework.commontoalltest.basetest;
import DDframework.pages.Homepage;
import DDframework.pages.Loginpage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Test2 extends basetest {
@Test
    public void logintest(){
        WebDriver driver= Driverhandle.getDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        Homepage home=new Homepage(driver);
        home.enterloginpage();

        Loginpage log=new Loginpage(driver);
        log.login("John Doe","ThisIsNotAPassword");

    }
}
