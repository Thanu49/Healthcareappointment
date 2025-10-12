package DDframework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {



    public Loginpage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="txt-username")
    WebElement user;

    @FindBy(name="password")
    WebElement pwd;

    @FindBy(id="btn-login")
    WebElement logbtn;

    @FindBy(xpath = "//h2[starts-with(text(),\"Make\")]")
    WebElement makeappointment;

    public void login(String usr,String passwd){
        user.sendKeys(usr);
        pwd.sendKeys(passwd);
        logbtn.click();

        String make=makeappointment.getText();
        System.out.println(make);
    }

}
