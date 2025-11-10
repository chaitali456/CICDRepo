package Chaitali.pageobjects;

import Chaitali.abstractcomponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends AbstractComponent {
    WebDriver driver;

    public CheckoutPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    By placeOrderBy=By.xpath("//a[contains(text(),'Place Order ')]");

    @FindBy(css = "[placeholder='Select Country']")
    WebElement selectCountry;


    @FindBy(xpath = "(//span[@class='ng-star-inserted'])[2]")
    WebElement countryOptionSelected;


    @FindBy(xpath = "//a[contains(text(),'Place Order ')]")
    WebElement placeOrderButton;

    public void setSelectCountry(String country){
        usingActionsClassSendKeys(selectCountry,country);
        countryOptionSelected.click();


    }

    public ConfirmationPage clickPlaceOrderButton(){
        scrollToParticularElement(placeOrderButton);
        waitForElementToBeClickable(placeOrderBy);
        placeOrderButton.click();
        ConfirmationPage confirmationPage=new ConfirmationPage(driver);
        return confirmationPage;
    }

}
