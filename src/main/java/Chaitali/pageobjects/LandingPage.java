package Chaitali.pageobjects;

import Chaitali.abstractcomponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponent {

    WebDriver driver;

    public LandingPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id="userEmail")
    WebElement userName;

    @FindBy(id="userPassword")
    WebElement userPass;

    @FindBy(id="login")
    WebElement loginButton;

    @FindBy(css = "div[class*='flyInOut ']")
    WebElement errorMsg;

    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client/");
    }

    public String getErrorMsgText(){
        waitForWebElementToAppear(errorMsg);
        String text=errorMsg.getText();
        return text;
    }
    public ProductCataloguePage loginApplication(String uname,String password){
        userName.sendKeys(uname);
        userPass.sendKeys(password);
        loginButton.click();
        ProductCataloguePage productCataloguePage=new ProductCataloguePage(driver);
        return productCataloguePage;
    }




}
