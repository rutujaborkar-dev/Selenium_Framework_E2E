package Website_Demo;

import AbstractComponents.TestComponents.BaseTests;
import org.CartPage;
import org.ProductCatalog;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidations extends BaseTests {
    @Test(groups = {"ErrorHandling"}, retryAnalyzer = RetryMechanism.class)
    public void LoginErrorValidation() throws IOException, InterruptedException {
        String productName = "ZARA COAT 3";
        //  LandingPage landingPage = launchApplication();
        landingPage.LoginApp("Rutuja@gmail.com", "Rutuja@123");
        Assert.assertEquals("Incorrect email or password.",landingPage.getErrorMessage());

    }

    public void ProductErrorValidation() throws IOException, InterruptedException {
        String productName = "ZARA COAT 3";
        //  LandingPage landingPage = launchApplication();
        ProductCatalog productCatalog = landingPage.LoginApp("rutu@gmail.com", "Tasdapen@123");
        productCatalog.addProductToCart(productName);
       List<WebElement> products= productCatalog.getProductList();
        CartPage cartPage = productCatalog.goToCart();

        Boolean match = cartPage.verifyProductDisplay(productName);
        Assert.assertTrue(match);

    }
}