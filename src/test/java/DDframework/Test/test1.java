package DDframework.Test;

import DDframework.Drivermanager.Driverhandle;
import DDframework.commontoalltest.basetest;
import DDframework.pages.Homepage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class test1 extends basetest {

    WebDriver driver;
    @Test

    public void test1(){
        driver= Driverhandle.getDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");

        Homepage home=new Homepage(driver);
        home.enterloginpage();
    }
}
