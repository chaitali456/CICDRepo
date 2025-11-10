package Chaitali.pageobjects;

import Chaitali.abstractcomponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class CartPage extends AbstractComponent {

    WebDriver driver;
    public CartPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css = "div.cartSection h3")
    List<WebElement> cartProducts;


    @FindBy(xpath = "//button[contains(text(),'Checkout')]")
    WebElement checkoutButton;
    public Boolean verifyCartProducts(String prodName){
        Boolean match=cartProducts.stream().anyMatch(prod->prod.getText().equalsIgnoreCase(prodName));
        return match;

    }

    public CheckoutPage clickOnCheckoutButton(){
        scrollToParticularElement(checkoutButton);
        waitForWebElementToAppear(checkoutButton);
        checkoutButton.click();
        CheckoutPage checkoutPage=new CheckoutPage(driver);
        return checkoutPage;
    }
}
