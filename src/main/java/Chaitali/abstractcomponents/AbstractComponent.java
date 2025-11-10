package Chaitali.abstractcomponents;

import Chaitali.pageobjects.CartPage;
import Chaitali.pageobjects.OrdersPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractComponent {
    WebDriver driver;

    public AbstractComponent(WebDriver driver){


        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(css = "button[routerlink*='cart']")
    WebElement cartButton;

    @FindBy(css = "button[routerlink*='myorders']")
    WebElement myOrderstButton;

    public void waitForElementToAppear(By findBy){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    public void waitForWebElementToAppear(WebElement findBy){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(findBy));
    }

    public void waitForElementToBeClickable(By findBy){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(findBy));
    }

    public void waitForElementToDisappear(WebElement ele){
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOf(ele));
    }

    public void usingActionsClassSendKeys(WebElement ele,String value){
        Actions a=new Actions(driver);
        a.sendKeys(ele,value).build().perform();
    }

    public void scrollToParticularElement(WebElement ele){
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView(true);",ele);
    }
    public CartPage clickOnCartButton(){
        cartButton.click();
        CartPage cartPage=new CartPage(driver);
        return cartPage;

    }

    public OrdersPage clickOnmyOrdersButton(){
        myOrderstButton.click();
        OrdersPage ordersPage=new OrdersPage(driver);
        return ordersPage;

    }

}
