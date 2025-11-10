package Chaitali.pageobjects;

import Chaitali.abstractcomponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrdersPage extends AbstractComponent {

    WebDriver driver;

    public OrdersPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath="//tr/td[2]")
    List<WebElement> orders;


    public Boolean verifyOrderListProducts(String prodName){
        Boolean match=orders.stream().anyMatch(prod->prod.getText().equalsIgnoreCase(prodName));
        return match;

    }





}
