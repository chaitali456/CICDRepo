package Chaitali;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class StandaloneTest {
    public static void main(String[] args) {

        String prodName="ADIDAS ORIGINAL";

        ChromeOptions op=new ChromeOptions();
        op.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver(op);

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://rahulshettyacademy.com/client/");

        driver.findElement(By.id("userEmail")).sendKeys("Jiya@gmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("12345678");
        driver.findElement(By.id("login")).click();

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
        List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));

        WebElement productnew=products.stream().filter(product->product.findElement(By.tagName("b")).getText().equals(prodName)).findFirst().orElse(null);

        productnew.findElement(By.cssSelector("div.card-body button:last-of-type")).click();

        WebElement toaster=driver.findElement(By.id("toast-container"));


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
        toaster.isDisplayed();

        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

        driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();

        List<WebElement> cartProducts=driver.findElements(By.cssSelector("div.cartSection h3"));

        Boolean match=cartProducts.stream().anyMatch(prod->prod.getText().equalsIgnoreCase(prodName));

        Assert.assertTrue(match);

        driver.findElement(By.xpath("//button[contains(text(),'Checkout')]")).click();

        Actions a=new Actions(driver);

        a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"india").build().perform();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results.list-group.ng-star-inserted")));

        driver.findElement(By.xpath("(//span[@class='ng-star-inserted'])[2]")).click();


        //WebElement placeOrderButton=driver.findElement(By.cssSelector(".action__submit"));
        WebElement placeOrderButton=driver.findElement(By.xpath("//a[contains(text(),'Place Order ')]"));

        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView(true);",placeOrderButton);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Place Order ')]")));
        placeOrderButton.click();

        String confirmMsg=driver.findElement(By.cssSelector(".hero-primary")).getText();

        Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));

        driver.close();





    }
}
