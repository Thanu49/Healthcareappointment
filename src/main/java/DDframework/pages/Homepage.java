package DDframework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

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
    }
}
