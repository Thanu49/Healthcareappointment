package DDframework.commontoalltest;

import DDframework.Drivermanager.Driverhandle;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class basetest {
    @BeforeMethod
    public void init(){
        Driverhandle.driverinit("chrome");
    }
    @AfterMethod
    public void teardown(){
        Driverhandle.drivertear();
    }
}
