package Cucumber;

import AbstractComponents.TestComponents.BaseTests;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;

public class StepDefinitionImpl extends BaseTests
{
    public LandingPage landingPage;
    public ProductCatalog productCatalog;
    public ConfirmationPage confirmationPage;


    @Given("I landed on Ecommarce website")

    public void I_landed_on_Ecommarce_website() throws IOException
    {

        landingPage = launchApplication() ;
    }

    @Given("^Logged in with Username (.+) and Password (.+)$")
    public void Logged_in_with_Username_and_Password(String Username, String password)
    {
        productCatalog=  landingPage.LoginApp(Username, password);
    }

    @When("^I add the (.+) to the cart$")
    public void I_add_the_to_the_cart(String productname)
    {
        List<WebElement> products = productCatalog.getProductList();
        productCatalog.addProductToCart(productname);
    }

    @When("^checkout (.+) and submit the order$")
    public void checkout_and_submit_the_order(String productname)
    {
        CartPage cartPage =productCatalog.goToCart();
        Boolean match = cartPage.verifyProductDisplay(productname);
        Assert.assertTrue(match);
        CheckOutPage checkOutPage = cartPage.goToCheckout();
        checkOutPage.selectCountry("India");
        confirmationPage =  checkOutPage.suubmitOrder();
    }

    @Then("{string} message is displayed on confirmation page")
     public void message_is_displayed_on_confirmation_page(String string)
    {
        String confirm  = confirmationPage.verifyConfirmationmsg();
        Assert.assertTrue(confirm.equalsIgnoreCase(string));
        driver.close();
    }

    @Then("^\"([^\"]*)\" message is displayed$")
    public void message_is_displayed(String expectedMessage) {
        Assert.assertEquals(expectedMessage, landingPage.getErrorMessage());
        driver.close();
    }

}
