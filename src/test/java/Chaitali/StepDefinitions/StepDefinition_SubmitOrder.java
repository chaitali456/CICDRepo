package Chaitali.StepDefinitions;

import Chaitali.TestComponents.BaseTest;
import Chaitali.pageobjects.CartPage;
import Chaitali.pageobjects.CheckoutPage;
import Chaitali.pageobjects.ConfirmationPage;
import Chaitali.pageobjects.ProductCataloguePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class StepDefinition_SubmitOrder extends BaseTest {
    /*public ProductCataloguePage productCataloguePage;
    public CartPage cartPage;
    public CheckoutPage checkoutPage;
    public ConfirmationPage confirmationPage;
    @Given("^ Logged in with (.+) and (.+) $")
    public void logged_in_with_jiya_gmail_com_and(String Uname,String Password) {
         productCataloguePage = landingPage.loginApplication(Uname, Password);
    }
    @When(":I add <PodName> to cart")
    public void i_add_pod_name_to_cart(String prodName) {
        List<WebElement> products = productCataloguePage.getProductList();
        //productCataloguePage.getProductByName(prodName);
        productCataloguePage.addProductToCart(prodName);
         cartPage = productCataloguePage.clickOnCartButton();
    }
    @When(": Checkout ADIDAS ORIGINAL and submit the order")
    public void checkout_adidas_original_and_submit_the_order(String prodName) {
        Boolean match = cartPage.verifyCartProducts(prodName);
        Assert.assertTrue(match);
        checkoutPage = cartPage.clickOnCheckoutButton();

        checkoutPage.setSelectCountry("india");
        confirmationPage = checkoutPage.clickPlaceOrderButton();
    }
    @Then(":{string} message is displayed on Confirmaton page")
    public void message_is_displayed_on_confirmaton_page(String string) {
        String confirmMsg = confirmationPage.getConfirmText();

        Assert.assertTrue(confirmMsg.equalsIgnoreCase(string));

    }
*/


}
