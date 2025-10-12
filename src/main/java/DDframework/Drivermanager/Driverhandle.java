package DDframework.Drivermanager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.sql.DriverManager;

public class Driverhandle {

    public static WebDriver getDriver() {
        return driver;
    }

    public static void setDriver(WebDriver driver) {
        Driverhandle.driver = driver;
    }

    public static  WebDriver driver;

    public static void driverinit(String browser){
        if(driver==null){
            switch (browser){
                case "chrome":
                    ChromeOptions chromeOptions=new ChromeOptions();
                    chromeOptions.addArguments("--start-maximized");
                    driver=new ChromeDriver(chromeOptions);
                    break;
                case "edge":
                    EdgeOptions edgeOptions=new EdgeOptions();
                    edgeOptions.addArguments("---start-maximized");
                    driver=new EdgeDriver(edgeOptions);
                    break;
                default:
                    System.out.println("browser not selected properly");
                    break;
            }
        }
    }

    public static  void drivertear(){
        if(driver!=null){
            driver.quit();
            driver=null;
        }
    }


}
