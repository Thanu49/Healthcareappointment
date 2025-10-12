package DDframework.pages;

import DDframework.Drivermanager.Driverhandle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Homepage {

    public Homepage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//a[contains(text(),\"Make\")]")
    WebElement appointment;

    @FindBy(xpath = "//h2[contains(text(),\"Login\")]")
    WebElement Loginpagedash;

    public void enterloginpage(){
        appointment.click();
        String login=Loginpagedash.getText();
        System.out.println(login);

        WebDriverWait wait=new WebDriverWait(Driverhandle.getDriver(), Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOf(Loginpagedash));
    }
}
