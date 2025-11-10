package Chaitali;

import Chaitali.TestComponents.BaseTest;
import Chaitali.pageobjects.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class SubmitOrder extends BaseTest {

    //String prodName = "ADIDAS ORIGINAL";
    @Test(dataProvider = "getData",groups = {"Purchase"})
    public void submitOrder(HashMap<String,String> input) throws IOException {

        // ChromeOptions op=new ChromeOptions();
        //op.addArguments("--incognito");
        //WebDriverManager.chromedriver().setup();
        //WebDriver driver=new ChromeDriver(op);

        //driver.manage().window().maximize();

        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        /*LandingPage landingPag
        e=new LandingPage(driver);
        landingPage.goTo();*/
        //LandingPage landingPage = launchApplication();
        ProductCataloguePage productCataloguePage = landingPage.loginApplication(input.get("email"), input.get("password"));


//        driver.get("https://rahulshettyacademy.com/client/");
//
//        driver.findElement(By.id("userEmail")).sendKeys("Jiya@gmail.com");
//        driver.findElement(By.id("userPassword")).sendKeys("12345678");
//        driver.findElement(By.id("login")).click();

        //WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
        // List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
        //ProductCataloguePage productCataloguePage=new ProductCataloguePage(driver);
        List<WebElement> products = productCataloguePage.getProductList();
        //productCataloguePage.getProductByName(prodName);
        productCataloguePage.addProductToCart(input.get("productName"));
        CartPage cartPage = productCataloguePage.clickOnCartButton();

        //CartPage cartPage=new CartPage(driver);
        Boolean match = cartPage.verifyCartProducts(input.get("productName"));
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.clickOnCheckoutButton();

        checkoutPage.setSelectCountry("india");
        ConfirmationPage confirmationPage = checkoutPage.clickPlaceOrderButton();

        //WebElement productnew=products.stream().filter(product->product.findElement(By.tagName("b")).getText().equals(prodName)).findFirst().orElse(null);

        // productnew.findElement(By.cssSelector("div.card-body button:last-of-type")).click();

        // WebElement toaster=driver.findElement(By.id("toast-container"));

        /*WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
        toaster.isDisplayed();*/

        //wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

        //driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();

        //List<WebElement> cartProducts=driver.findElements(By.cssSelector("div.cartSection h3"));

        //Boolean match=cartProducts.stream().anyMatch(prod->prod.getText().equalsIgnoreCase(prodName));


        //driver.findElement(By.xpath("//button[contains(text(),'Checkout')]")).click();

        //Actions a=new Actions(driver);

        //a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"india").build().perform();

        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results.list-group.ng-star-inserted")));

        //driver.findElement(By.xpath("(//span[@class='ng-star-inserted'])[2]")).click();


        //WebElement placeOrderButton=driver.findElement(By.cssSelector(".action__submit"));
        //WebElement placeOrderButton=driver.findElement(By.xpath("//a[contains(text(),'Place Order ')]"));

        // JavascriptExecutor js=(JavascriptExecutor)driver;
        //js.executeScript("arguments[0].scrollIntoView(true);",placeOrderButton);
        // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Place Order ')]")));
        // placeOrderButton.click();


        String confirmMsg = confirmationPage.getConfirmText();

        Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));

        //tearDown();


    }
    @Test(dependsOnMethods={"submitOrder"})
    public void orderHistory() throws IOException {

        String prodName = "ADIDAS ORIGINAL";

        ProductCataloguePage productCataloguePage = landingPage.loginApplication("Jiya@gmail.com", "12345678");
        OrdersPage ordersPage=productCataloguePage.clickOnmyOrdersButton();
        Assert.assertTrue(ordersPage.verifyOrderListProducts(prodName));



    }

   /* @DataProvider
    public Object[][] getData(){
        return new Object[][]{{"Jiya@gmail.com", "12345678","ADIDAS ORIGINAL"},{"Jiya2@gmail.com", "12345678","ZARA COAT 3"}};
    }*/

    @DataProvider
    public Object[][] getData() throws IOException {
        /*HashMap<String,String> map=new HashMap<String,String>();
        map.put("email","Jiya@gmail.com");
        map.put("password","12345678");
        map.put("productName","ADIDAS ORIGINAL");

        HashMap<String,String> map2=new HashMap<String,String>();
        map2.put("email","Jiya2@gmail.com");
        map2.put("password","12345678");
        map2.put("productName","ZARA COAT 3");*/

        List<HashMap<String,String>> data=getJsonDatatoMap(System.getProperty("user.dir")+"\\src\\test\\java\\Chaitali\\data\\PurchaseOrder.json");
        return new Object[][]{{data.get(0)},{data.get(1)}};

    }


}
