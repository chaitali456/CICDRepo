package Chaitali;

import Chaitali.TestComponents.BaseTest;
import Chaitali.TestComponents.Retry;
import Chaitali.pageobjects.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidation extends BaseTest {


    @Test(groups = {"Error Validation"},retryAnalyzer = Retry.class)
    public void errorValidation() throws IOException {
        //driver.get("https://www.google.com/");
        //System.out.println(driver.getTitle());


        String prodName = "ADIDAS ORIGINAL";
        ProductCataloguePage productCataloguePage = landingPage.loginApplication("Jiya@gmail.com", "1");
        Assert.assertEquals(landingPage.getErrorMsgText(),"Incorrec email or password.");



    }


}
