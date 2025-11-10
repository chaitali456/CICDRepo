package Chaitali.pageobjects;

import Chaitali.abstractcomponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCataloguePage extends AbstractComponent {

    WebDriver driver;

    public ProductCataloguePage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(css=".mb-3")
    List<WebElement> products;

    @FindBy(css = ".ng-animating")
    WebElement loadSpinner;




    By productsBy= By.cssSelector(".mb-3");
    By tagBy=By.tagName("b");

    By addToCart=By.cssSelector("div.card-body button:last-of-type");
    By ToastMsg=By.id("toast-container");

    public List<WebElement> getProductList(){
        waitForElementToAppear(productsBy);
        return products;
    }

    public  WebElement getProductByName(String prodName){
        WebElement productnew=products.stream().filter(product->product.findElement(tagBy).getText().equals(prodName)).findFirst().orElse(null);
        return productnew;
    }

    public void addProductToCart(String prodName){
        getProductByName(prodName).findElement(addToCart).click();
        waitForElementToAppear(ToastMsg);
        waitForElementToDisappear(loadSpinner);
    }




}
